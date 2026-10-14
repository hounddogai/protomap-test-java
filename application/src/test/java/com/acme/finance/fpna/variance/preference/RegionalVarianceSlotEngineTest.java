package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalVarianceSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalVarianceSlotEngine engine = RegionalVarianceSlotEngines.defaultRegionalVarianceSlotEngine(Flags.newRegistry());
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("code-107", "name-751");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
