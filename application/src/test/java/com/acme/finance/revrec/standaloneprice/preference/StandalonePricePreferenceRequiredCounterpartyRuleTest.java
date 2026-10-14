package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePreferenceRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        StandalonePricePreferenceRequiredCounterpartyRule rule = new StandalonePricePreferenceRequiredCounterpartyRule("standalone price preference needs a value");
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
