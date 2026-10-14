package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ApprovalChainGroupNotesLengthRule rule = new ApprovalChainGroupNotesLengthRule(64);
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
