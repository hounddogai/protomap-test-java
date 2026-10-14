package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachPreferenceStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        LimitBreachPreferenceStartsAtRangeRule rule = new LimitBreachPreferenceStartsAtRangeRule(80, 255);
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("x", "y");
        item.setStartsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
