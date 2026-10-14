package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultApprovalChainProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultApprovalChainProfileLabelLengthRule rule = new DefaultApprovalChainProfileLabelLengthRule(3600);
        DefaultApprovalChainProfile item = DefaultApprovalChainProfiles.newDefaultApprovalChainProfile("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
