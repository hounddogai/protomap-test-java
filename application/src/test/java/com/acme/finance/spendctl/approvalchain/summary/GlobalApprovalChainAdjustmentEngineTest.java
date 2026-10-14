package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalApprovalChainAdjustmentEngine engine = GlobalApprovalChainAdjustmentEngines.defaultGlobalApprovalChainAdjustmentEngine();
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("code-434", "name-791");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
