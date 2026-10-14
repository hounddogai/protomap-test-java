package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainCycleRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        ApprovalChainCycleRequiredUnitRule rule = new ApprovalChainCycleRequiredUnitRule("approval chain cycle needs a value");
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
