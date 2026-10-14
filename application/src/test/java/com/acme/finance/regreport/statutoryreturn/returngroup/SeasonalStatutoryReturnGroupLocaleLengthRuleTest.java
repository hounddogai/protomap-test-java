package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        SeasonalStatutoryReturnGroupLocaleLengthRule rule = new SeasonalStatutoryReturnGroupLocaleLengthRule(80);
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("x", "y");
        item.setLocale("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
