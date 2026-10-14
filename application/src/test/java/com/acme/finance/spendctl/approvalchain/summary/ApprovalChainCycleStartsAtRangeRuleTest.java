package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainCycleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        ApprovalChainCycleStartsAtRangeRule rule = new ApprovalChainCycleStartsAtRangeRule(16, 3600);
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("x", "y");
        item.setStartsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
