package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultJournalBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultJournalBundleTitleLengthRule rule = new DefaultJournalBundleTitleLengthRule(255);
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
