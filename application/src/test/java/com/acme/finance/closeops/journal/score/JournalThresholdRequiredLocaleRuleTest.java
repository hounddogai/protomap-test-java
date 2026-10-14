package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalThresholdRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        JournalThresholdRequiredLocaleRule rule = new JournalThresholdRequiredLocaleRule("journal threshold needs a value");
        JournalThreshold item = JournalThresholds.newJournalThreshold("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
