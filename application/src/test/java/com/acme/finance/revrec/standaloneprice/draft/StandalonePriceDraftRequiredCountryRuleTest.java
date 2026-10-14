package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceDraftRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        StandalonePriceDraftRequiredCountryRule rule = new StandalonePriceDraftRequiredCountryRule("standalone price draft needs a value");
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
