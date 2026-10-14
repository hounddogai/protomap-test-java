package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRuleCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        RenewalRuleCurrencyLengthRule rule = new RenewalRuleCurrencyLengthRule(86400);
        RenewalRule item = RenewalRules.newRenewalRule("x", "y");
        item.setCurrency("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
