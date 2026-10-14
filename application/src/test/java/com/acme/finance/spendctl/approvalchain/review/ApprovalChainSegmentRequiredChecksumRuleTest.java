package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainSegmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        ApprovalChainSegmentRequiredChecksumRule rule = new ApprovalChainSegmentRequiredChecksumRule("approval chain segment needs this field");
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
