package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LimitBreachPreferenceRequiredNameRule rule = new LimitBreachPreferenceRequiredNameRule("limit breach preference needs an entry");
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
