package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTierRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LimitBreachTierRequiredNameRule rule = new LimitBreachTierRequiredNameRule("limit breach tier needs an entry");
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
