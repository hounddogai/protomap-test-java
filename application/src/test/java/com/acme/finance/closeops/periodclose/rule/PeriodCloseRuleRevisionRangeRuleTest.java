package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRuleRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        PeriodCloseRuleRevisionRangeRule rule = new PeriodCloseRuleRevisionRangeRule(120, 3600);
        PeriodCloseRule item = PeriodCloseRules.newPeriodCloseRule("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
