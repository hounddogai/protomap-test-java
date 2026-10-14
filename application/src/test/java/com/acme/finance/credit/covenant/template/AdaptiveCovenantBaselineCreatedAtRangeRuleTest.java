package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        AdaptiveCovenantBaselineCreatedAtRangeRule rule = new AdaptiveCovenantBaselineCreatedAtRangeRule(1000, 3600);
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
