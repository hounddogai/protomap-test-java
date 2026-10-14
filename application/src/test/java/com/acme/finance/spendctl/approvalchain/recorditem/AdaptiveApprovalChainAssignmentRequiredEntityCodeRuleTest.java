package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainAssignmentRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        AdaptiveApprovalChainAssignmentRequiredEntityCodeRule rule = new AdaptiveApprovalChainAssignmentRequiredEntityCodeRule(
                "adaptive approval chain assignment needs an entry");
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
