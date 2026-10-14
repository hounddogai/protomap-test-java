package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalBundleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalJournalBundleCodeLengthRule rule = new SeasonalJournalBundleCodeLengthRule(16);
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
