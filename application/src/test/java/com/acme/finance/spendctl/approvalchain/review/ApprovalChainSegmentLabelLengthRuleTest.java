package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainSegmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ApprovalChainSegmentLabelLengthRule rule = new ApprovalChainSegmentLabelLengthRule(86400);
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
