package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnSnapshotRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        TaxReturnSnapshotRequiredLocaleRule rule = new TaxReturnSnapshotRequiredLocaleRule("tax return snapshot needs a value");
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
