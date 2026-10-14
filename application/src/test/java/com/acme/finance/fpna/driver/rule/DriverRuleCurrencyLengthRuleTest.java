package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRuleCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        DriverRuleCurrencyLengthRule rule = new DriverRuleCurrencyLengthRule(255);
        DriverRule item = DriverRules.newDriverRule("x", "y");
        item.setCurrency("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
