package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StandalonePricePreferenceNameLengthRule rule = new StandalonePricePreferenceNameLengthRule(80);
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
