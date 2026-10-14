package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveRatingMappingRequiredCodeRule rule = new AdaptiveRatingMappingRequiredCodeRule("adaptive rating mapping needs a value");
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
