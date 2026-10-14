package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnTargetRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        StatutoryReturnTargetRequiredCountryRule rule = new StatutoryReturnTargetRequiredCountryRule("statutory return target needs an entry");
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
