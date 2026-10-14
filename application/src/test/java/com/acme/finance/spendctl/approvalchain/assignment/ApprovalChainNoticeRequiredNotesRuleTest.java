package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainNoticeRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ApprovalChainNoticeRequiredNotesRule rule = new ApprovalChainNoticeRequiredNotesRule("approval chain notice needs an entry");
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
