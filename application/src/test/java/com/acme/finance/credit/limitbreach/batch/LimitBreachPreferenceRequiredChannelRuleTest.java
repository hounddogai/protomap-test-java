package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachPreferenceRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        LimitBreachPreferenceRequiredChannelRule rule = new LimitBreachPreferenceRequiredChannelRule("limit breach preference needs this field");
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
