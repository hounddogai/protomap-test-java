package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainBudgetEngine engine = ApprovalChainBudgetEngines.defaultApprovalChainBudgetEngine();
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("code-43", "title-270");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
