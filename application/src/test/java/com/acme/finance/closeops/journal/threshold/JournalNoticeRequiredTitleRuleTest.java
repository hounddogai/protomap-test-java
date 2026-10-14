package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalNoticeRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        JournalNoticeRequiredTitleRule rule = new JournalNoticeRequiredTitleRule("journal notice needs this field");
        JournalNotice item = JournalNotices.newJournalNotice("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
