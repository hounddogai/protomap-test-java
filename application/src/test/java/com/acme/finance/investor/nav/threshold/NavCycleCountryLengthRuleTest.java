package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavCycleCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        NavCycleCountryLengthRule rule = new NavCycleCountryLengthRule(120);
        NavCycle item = NavCycles.newNavCycle("x", "y");
        item.setCountry("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
