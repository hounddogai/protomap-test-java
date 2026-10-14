package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ApprovalChainCycleLabelLengthRule rule = new ApprovalChainCycleLabelLengthRule(3600);
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
