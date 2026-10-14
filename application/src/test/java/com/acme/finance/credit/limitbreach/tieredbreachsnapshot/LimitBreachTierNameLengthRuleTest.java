package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTierNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LimitBreachTierNameLengthRule rule = new LimitBreachTierNameLengthRule(16);
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
