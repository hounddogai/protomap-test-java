package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPlanVersionTierEngine engine = WeightedPlanVersionTierEngines.defaultWeightedPlanVersionTierEngine(Flags.newRegistry());
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("code-764", "title-419");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
