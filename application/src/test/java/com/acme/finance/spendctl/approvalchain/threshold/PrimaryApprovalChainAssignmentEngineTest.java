package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryApprovalChainAssignmentEngine engine = PrimaryApprovalChainAssignmentEngines.defaultPrimaryApprovalChainAssignmentEngine();
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("code-70", "label-880");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
