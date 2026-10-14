package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnProfilePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        StatutoryReturnProfilePrincipalRangeRule rule = new StatutoryReturnProfilePrincipalRangeRule(1.2, 1456.2);
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("x", "y");
        item.setPrincipal(1457.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
