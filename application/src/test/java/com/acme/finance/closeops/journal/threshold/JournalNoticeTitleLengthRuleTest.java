package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalNoticeTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        JournalNoticeTitleLengthRule rule = new JournalNoticeTitleLengthRule(3600);
        JournalNotice item = JournalNotices.newJournalNotice("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
