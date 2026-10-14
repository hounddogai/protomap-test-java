package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StandalonePricePreferenceRequiredCodeRule rule = new StandalonePricePreferenceRequiredCodeRule("standalone price preference needs a value");
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
