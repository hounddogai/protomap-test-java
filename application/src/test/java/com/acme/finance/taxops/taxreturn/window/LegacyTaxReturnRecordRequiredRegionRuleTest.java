package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnRecordRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        LegacyTaxReturnRecordRequiredRegionRule rule = new LegacyTaxReturnRecordRequiredRegionRule("legacy tax return record needs an entry");
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
