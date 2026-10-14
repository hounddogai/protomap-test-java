package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRuleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PeriodCloseRuleWindowDaysRangeRule rule = new PeriodCloseRuleWindowDaysRangeRule(16, 80);
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("x", "y");
        item.setWindowDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
