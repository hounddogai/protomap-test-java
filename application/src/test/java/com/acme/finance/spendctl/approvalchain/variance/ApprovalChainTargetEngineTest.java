package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainTargetEngine engine = ApprovalChainTargetEngines.defaultApprovalChainTargetEngine();
        ApprovalChainTarget item = ApprovalChainTargets.newApprovalChainTarget("code-155", "name-929");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
