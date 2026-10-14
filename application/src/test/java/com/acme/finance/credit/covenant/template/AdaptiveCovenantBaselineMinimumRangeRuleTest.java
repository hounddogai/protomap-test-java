package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCovenantBaselineMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        AdaptiveCovenantBaselineMinimumRangeRule rule = new AdaptiveCovenantBaselineMinimumRangeRule(1.8, 4912.9);
        AdaptiveCovenantBaseline item = AdaptiveCovenantBaselines.newAdaptiveCovenantBaseline("x", "y");
        item.setMinimum(4914.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
