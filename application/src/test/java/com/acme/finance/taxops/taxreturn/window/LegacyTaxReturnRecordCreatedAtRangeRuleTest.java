package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        LegacyTaxReturnRecordCreatedAtRangeRule rule = new LegacyTaxReturnRecordCreatedAtRangeRule(32, 64);
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
