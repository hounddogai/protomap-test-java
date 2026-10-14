package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainThresholdEngine engine = ApprovalChainThresholdEngines.defaultApprovalChainThresholdEngine();
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("code-211", "label-203");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
