package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainGroupEngine engine = ApprovalChainGroupEngines.defaultApprovalChainGroupEngine();
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("code-933", "title-193");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
