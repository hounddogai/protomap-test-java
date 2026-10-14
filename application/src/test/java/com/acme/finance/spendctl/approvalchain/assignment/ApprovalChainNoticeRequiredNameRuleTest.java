package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ApprovalChainNoticeRequiredNameRule rule = new ApprovalChainNoticeRequiredNameRule("approval chain notice needs an entry");
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
