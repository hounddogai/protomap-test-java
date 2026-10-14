package com.acme.finance.closeops.periodclose.closerule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseThresholdRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PeriodCloseThresholdRequiredTitleRule rule = new PeriodCloseThresholdRequiredTitleRule("period close threshold needs this field");
        PeriodCloseThreshold item = PeriodCloseThresholds.newPeriodCloseThreshold("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
