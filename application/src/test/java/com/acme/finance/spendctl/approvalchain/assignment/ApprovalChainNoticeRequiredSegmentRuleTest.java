package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainNoticeRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ApprovalChainNoticeRequiredSegmentRule rule = new ApprovalChainNoticeRequiredSegmentRule("approval chain notice needs this field");
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
