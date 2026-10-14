package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        TieredLimitBreachGroupCountryLengthRule rule = new TieredLimitBreachGroupCountryLengthRule(1000);
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("x", "y");
        item.setCountry("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
