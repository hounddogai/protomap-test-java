package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBaselineAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CovenantBaselineAmountRangeRule rule = new CovenantBaselineAmountRangeRule(7.9, 4584.8);
        CovenantBaseline item = CovenantBaselines.newCovenantBaseline("x", "y");
        item.setAmount(4586.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
