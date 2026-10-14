package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptiveRatingMappingRequiredNameRule rule = new AdaptiveRatingMappingRequiredNameRule("adaptive rating mapping needs this field");
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
