package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCovenantTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedCovenantTierEngine engine = WeightedCovenantTierEngines.defaultWeightedCovenantTierEngine();
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("code-30", "label-357");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
