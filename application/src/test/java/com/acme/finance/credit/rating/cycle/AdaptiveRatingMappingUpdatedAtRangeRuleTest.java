package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        AdaptiveRatingMappingUpdatedAtRangeRule rule = new AdaptiveRatingMappingUpdatedAtRangeRule(255, 86400);
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
