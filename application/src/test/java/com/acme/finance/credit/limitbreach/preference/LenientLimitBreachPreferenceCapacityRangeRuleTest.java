package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        LenientLimitBreachPreferenceCapacityRangeRule rule = new LenientLimitBreachPreferenceCapacityRangeRule(16, 16);
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("x", "y");
        item.setCapacity(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
