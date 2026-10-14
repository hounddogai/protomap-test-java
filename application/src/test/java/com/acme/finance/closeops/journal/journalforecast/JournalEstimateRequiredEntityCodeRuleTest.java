package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalEstimateRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        JournalEstimateRequiredEntityCodeRule rule = new JournalEstimateRequiredEntityCodeRule("journal estimate needs an entry");
        JournalEstimate item = JournalEstimates.newJournalEstimate("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
