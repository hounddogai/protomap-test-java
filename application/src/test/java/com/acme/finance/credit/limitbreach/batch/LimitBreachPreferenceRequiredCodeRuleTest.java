package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachPreferenceRequiredCodeRule rule = new LimitBreachPreferenceRequiredCodeRule("limit breach preference needs this field");
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
