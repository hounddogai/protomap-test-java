package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalJournalBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalJournalBundleRequiredCodeRule rule = new SeasonalJournalBundleRequiredCodeRule("seasonal journal bundle needs an entry");
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
