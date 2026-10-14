package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultJournalBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultJournalBundleRequiredCodeRule rule = new DefaultJournalBundleRequiredCodeRule("default journal bundle needs a value");
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
