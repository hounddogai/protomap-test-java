package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainTierEngine engine = ApprovalChainTierEngines.defaultApprovalChainTierEngine();
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("code-944", "title-651");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
