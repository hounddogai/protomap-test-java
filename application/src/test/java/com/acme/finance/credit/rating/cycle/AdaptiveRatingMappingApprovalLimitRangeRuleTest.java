package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingMappingApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        AdaptiveRatingMappingApprovalLimitRangeRule rule = new AdaptiveRatingMappingApprovalLimitRangeRule(3.4, 2536.9);
        AdaptiveRatingMapping item = AdaptiveRatingMappings.newAdaptiveRatingMapping("x", "y");
        item.setApprovalLimit(2538.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
