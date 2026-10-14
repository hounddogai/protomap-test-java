package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ApprovalChainSegmentRequiredCodeRule rule = new ApprovalChainSegmentRequiredCodeRule("approval chain segment needs a value");
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
