package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalTaxReturnProfileTitleLengthRule rule = new RegionalTaxReturnProfileTitleLengthRule(3600);
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
