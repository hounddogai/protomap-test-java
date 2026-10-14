package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        RegionalTaxReturnProfileTimezoneLengthRule rule = new RegionalTaxReturnProfileTimezoneLengthRule(16);
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
