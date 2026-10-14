package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionWindowCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ProvisionWindowCurrencyLengthRule rule = new ProvisionWindowCurrencyLengthRule(120);
        ProvisionWindow item = ProvisionWindows.newProvisionWindow("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
