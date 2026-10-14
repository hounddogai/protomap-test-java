package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfileWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        RegionalTaxReturnProfileWeightRangeRule rule = new RegionalTaxReturnProfileWeightRangeRule(9.4, 4012.4);
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("x", "y");
        item.setWeight(4013.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
