package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ApprovalChainGroupRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        ApprovalChainGroupRequiredNotesRule rule = new ApprovalChainGroupRequiredNotesRule("approval chain group needs a value");
        ApprovalChainGroup item = ApprovalChainGroups.newApprovalChainGroup("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
