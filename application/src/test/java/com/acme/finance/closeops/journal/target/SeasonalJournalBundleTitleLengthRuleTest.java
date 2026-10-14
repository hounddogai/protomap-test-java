package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        SeasonalJournalBundleTitleLengthRule rule = new SeasonalJournalBundleTitleLengthRule(255);
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
