package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverRuleRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DriverRuleRequiredCurrencyRule rule = new DriverRuleRequiredCurrencyRule("driver rule needs an entry");
        DriverRule item = DriverRules.newDriverRule("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
