package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LegacyTaxReturnRecordTitleLengthRule rule = new LegacyTaxReturnRecordTitleLengthRule(120);
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
