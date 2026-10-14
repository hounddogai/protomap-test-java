package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnProfilePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RegionalTaxReturnProfilePrincipalRangeRule rule = new RegionalTaxReturnProfilePrincipalRangeRule(1.4, 3111.7);
        RegionalTaxReturnProfile item = RegionalTaxReturnProfiles.newRegionalTaxReturnProfile("x", "y");
        item.setPrincipal(3113.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
