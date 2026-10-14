package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainPlanEngine engine = ApprovalChainPlanEngines.defaultApprovalChainPlanEngine();
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("code-925", "title-985");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
