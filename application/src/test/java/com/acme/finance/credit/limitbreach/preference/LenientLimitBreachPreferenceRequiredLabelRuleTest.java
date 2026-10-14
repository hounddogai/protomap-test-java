package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientLimitBreachPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientLimitBreachPreferenceRequiredLabelRule rule = new LenientLimitBreachPreferenceRequiredLabelRule("lenient limit breach preference needs an entry");
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
