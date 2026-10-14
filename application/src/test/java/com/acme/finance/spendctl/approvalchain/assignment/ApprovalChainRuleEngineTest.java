package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ApprovalChainRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ApprovalChainRuleEngine engine = ApprovalChainRuleEngines.defaultApprovalChainRuleEngine(Flags.newRegistry());
        ApprovalChainRule item = ApprovalChainRules.newApprovalChainRule("code-287", "title-949");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
