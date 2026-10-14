package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnSnapshotWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        TaxReturnSnapshotWindowDaysRangeRule rule = new TaxReturnSnapshotWindowDaysRangeRule(255, 3600);
        TaxReturnSnapshot item = TaxReturnSnapshots.newTaxReturnSnapshot("x", "y");
        item.setWindowDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
