package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBaselineMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        CovenantBaselineMinimumRangeRule rule = new CovenantBaselineMinimumRangeRule(3.5, 1588.8);
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("x", "y");
        item.setMinimum(1590.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
