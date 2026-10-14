package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalPurchaseCardMilestoneEngine engine = RegionalPurchaseCardMilestoneEngines.defaultRegionalPurchaseCardMilestoneEngine();
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("code-250", "label-150");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
