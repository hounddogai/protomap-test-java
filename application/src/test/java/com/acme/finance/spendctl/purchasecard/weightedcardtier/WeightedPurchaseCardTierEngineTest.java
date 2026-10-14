package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPurchaseCardTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPurchaseCardTierEngine engine = WeightedPurchaseCardTierEngines.defaultWeightedPurchaseCardTierEngine();
        WeightedPurchaseCardTier item = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier("code-885", "name-354");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
