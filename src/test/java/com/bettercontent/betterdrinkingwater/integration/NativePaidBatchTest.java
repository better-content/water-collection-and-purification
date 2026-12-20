package com.bettercontent.betterdrinkingwater.integration;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class NativePaidBatchTest {
    @Test void freezesAllFiveCanonicalGroupsPerPaidCupWithoutConvertingSourceLabels() {
        var first = NativePaidBatch.add(Map.of(), Map.of("fruits", .8, "proteins", .4, "vegetables", .2));
        var whole = NativePaidBatch.add(first, Map.of("fruits", .8, "grains", .12, "dairy", .04));
        var perCup = NativePaidBatch.perCup(whole, 4);
        assertEquals(Map.of("fruits", .4, "proteins", .1, "vegetables", .05,
                "grains", .03, "dairy", .01), perCup);
        assertEquals(.8, first.get("fruits"), 1e-10); // later paid sources cannot mutate the first snapshot
        assertThrows(IllegalArgumentException.class,
                () -> NativePaidBatch.add(first, Map.of("sugar", .1)));
        assertThrows(IllegalArgumentException.class,
                () -> NativePaidBatch.perCup(whole, 13));
    }

    @Test void sumsDistinctCanonicalSourcesBeforeYieldDivisionAndFinalCap() {
        var whole = NativePaidBatch.add(Map.of(), Map.of("grains", .8));
        whole = NativePaidBatch.add(whole, Map.of("grains", .8, "proteins", .06));
        assertEquals(1.6, whole.get("grains"), 1e-10);
        var fourth = NativePaidBatch.perCup(whole, 4);
        assertEquals(.4, fourth.get("grains"), 1e-10); // NOT clamp(1.6)/4 = .25
        assertEquals(.015, fourth.get("proteins"), 1e-10);
        assertEquals(1, NativePaidBatch.perCup(Map.of("grains", 24.0), 12).get("grains"), 1e-10);
        assertThrows(IllegalArgumentException.class,
                () -> NativePaidBatch.add(Map.of(), Map.of("carbs", .6)));
        assertThrows(IllegalArgumentException.class,
                () -> NativePaidBatch.perCup(Map.of("grains", .2), 0));
    }
}
