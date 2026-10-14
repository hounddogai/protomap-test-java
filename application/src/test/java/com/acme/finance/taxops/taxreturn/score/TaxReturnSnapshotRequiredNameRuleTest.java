package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnSnapshotRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TaxReturnSnapshotRequiredNameRule rule = new TaxReturnSnapshotRequiredNameRule("tax return snapshot needs a value");
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
