package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualRuleRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        AccrualRuleRateRangeRule rule = new AccrualRuleRateRangeRule(8.7, 2443.7);
        AccrualRule item = AccrualRules.newAccrualRule("x", "y");
        item.setRate(2445.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
