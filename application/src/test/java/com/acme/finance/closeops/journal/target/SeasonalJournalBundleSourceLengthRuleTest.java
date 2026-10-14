package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalBundleSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        SeasonalJournalBundleSourceLengthRule rule = new SeasonalJournalBundleSourceLengthRule(80);
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
