package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalStatutoryReturnTargetCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        RegionalStatutoryReturnTargetCountryLengthRule rule = new RegionalStatutoryReturnTargetCountryLengthRule(64);
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
