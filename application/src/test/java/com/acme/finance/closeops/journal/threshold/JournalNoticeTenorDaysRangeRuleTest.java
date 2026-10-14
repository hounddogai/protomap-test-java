package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalNoticeTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        JournalNoticeTenorDaysRangeRule rule = new JournalNoticeTenorDaysRangeRule(120, 3600);
        JournalNotice item = JournalNotices.newJournalNotice("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
