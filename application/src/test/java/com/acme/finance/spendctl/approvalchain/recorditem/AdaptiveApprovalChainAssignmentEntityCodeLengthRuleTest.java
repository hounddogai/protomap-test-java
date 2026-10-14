package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainAssignmentEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        AdaptiveApprovalChainAssignmentEntityCodeLengthRule rule = new AdaptiveApprovalChainAssignmentEntityCodeLengthRule(86400);
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("x", "y");
        item.setEntityCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
