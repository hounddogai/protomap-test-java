package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        LegacyTaxReturnRecordRegionLengthRule rule = new LegacyTaxReturnRecordRegionLengthRule(120);
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("x", "y");
        item.setRegion("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
