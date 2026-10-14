package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationProfileCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        ConsolidationProfileCountryLengthRule rule = new ConsolidationProfileCountryLengthRule(255);
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
