package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainSegmentChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ApprovalChainSegmentChecksumLengthRule rule = new ApprovalChainSegmentChecksumLengthRule(80);
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
