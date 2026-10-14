package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRuleBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PeriodCloseRuleBatchSizeRangeRule rule = new PeriodCloseRuleBatchSizeRangeRule(80, 86400);
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
