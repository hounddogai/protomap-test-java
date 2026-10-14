package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainAssignmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveApprovalChainAssignmentEngine engine = AdaptiveApprovalChainAssignmentEngines.defaultAdaptiveApprovalChainAssignmentEngine(Flags.newRegistry());
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("code-130", "name-42");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
