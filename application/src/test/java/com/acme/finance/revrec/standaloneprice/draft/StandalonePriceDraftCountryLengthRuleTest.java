package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceDraftCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        StandalonePriceDraftCountryLengthRule rule = new StandalonePriceDraftCountryLengthRule(3600);
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
