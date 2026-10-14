package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveRatingMappingNameLengthRule rule = new AdaptiveRatingMappingNameLengthRule(16);
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
