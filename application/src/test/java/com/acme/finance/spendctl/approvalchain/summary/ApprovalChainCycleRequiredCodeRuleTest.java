package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainCycleRequiredCodeRule rule = new ApprovalChainCycleRequiredCodeRule("approval chain cycle needs an entry");
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
