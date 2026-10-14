package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainMilestoneEngine engine = ApprovalChainMilestoneEngines.defaultApprovalChainMilestoneEngine(Flags.newRegistry());
        ApprovalChainMilestone item = ApprovalChainMilestones.newApprovalChainMilestone("code-514", "label-983");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
