package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalThresholdRequiredCodeRule rule = new JournalThresholdRequiredCodeRule("journal threshold needs an entry");
        JournalThreshold item = JournalThresholds.newJournalThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
