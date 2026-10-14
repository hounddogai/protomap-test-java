package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultJournalBundleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DefaultJournalBundleAmountRangeRule rule = new DefaultJournalBundleAmountRangeRule(8.8, 1710.1);
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("x", "y");
        item.setAmount(1711.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
