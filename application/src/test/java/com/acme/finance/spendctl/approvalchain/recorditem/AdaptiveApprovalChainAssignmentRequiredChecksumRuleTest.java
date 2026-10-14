package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainAssignmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        AdaptiveApprovalChainAssignmentRequiredChecksumRule rule = new AdaptiveApprovalChainAssignmentRequiredChecksumRule(
                "adaptive approval chain assignment needs this field");
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
