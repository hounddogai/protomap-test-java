package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedApprovalChainAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedApprovalChainAssignmentEngine engine = BatchedApprovalChainAssignmentEngines.defaultBatchedApprovalChainAssignmentEngine();
        BatchedApprovalChainAssignment item = BatchedApprovalChainAssignments.newBatchedApprovalChainAssignment("code-454", "name-292");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
