package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceMappingCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        StandalonePriceMappingCountryLengthRule rule = new StandalonePriceMappingCountryLengthRule(64);
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
