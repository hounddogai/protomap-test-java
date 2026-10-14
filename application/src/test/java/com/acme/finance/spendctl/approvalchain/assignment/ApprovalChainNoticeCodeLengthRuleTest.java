package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ApprovalChainNoticeCodeLengthRule rule = new ApprovalChainNoticeCodeLengthRule(255);
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
