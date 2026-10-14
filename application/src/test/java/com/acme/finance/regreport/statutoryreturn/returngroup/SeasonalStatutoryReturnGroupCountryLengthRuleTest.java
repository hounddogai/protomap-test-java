package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        SeasonalStatutoryReturnGroupCountryLengthRule rule = new SeasonalStatutoryReturnGroupCountryLengthRule(120);
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("x", "y");
        item.setCountry("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
