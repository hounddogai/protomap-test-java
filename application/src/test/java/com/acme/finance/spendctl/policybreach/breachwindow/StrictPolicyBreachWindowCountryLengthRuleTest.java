package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        StrictPolicyBreachWindowCountryLengthRule rule = new StrictPolicyBreachWindowCountryLengthRule(86400);
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("x", "y");
        item.setCountry("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
