package com.acme.finance.closeops.elimination.eliminationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationDraftChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CappedEliminationDraftChannelLengthRule rule = new CappedEliminationDraftChannelLengthRule(3600);
        CappedEliminationDraft item = CappedEliminationDrafts.newCappedEliminationDraft("x", "y");
        item.setChannel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
