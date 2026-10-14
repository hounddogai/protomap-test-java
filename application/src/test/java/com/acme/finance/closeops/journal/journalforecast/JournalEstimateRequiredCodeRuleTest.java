package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalEstimateRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalEstimateRequiredCodeRule rule = new JournalEstimateRequiredCodeRule("journal estimate needs a value");
        JournalEstimate item = JournalEstimates.newJournalEstimate("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
