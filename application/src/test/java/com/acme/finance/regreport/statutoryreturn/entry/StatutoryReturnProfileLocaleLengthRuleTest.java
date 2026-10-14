package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnProfileLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        StatutoryReturnProfileLocaleLengthRule rule = new StatutoryReturnProfileLocaleLengthRule(3600);
        StatutoryReturnProfile item = StatutoryReturnProfiles.newStatutoryReturnProfile("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
