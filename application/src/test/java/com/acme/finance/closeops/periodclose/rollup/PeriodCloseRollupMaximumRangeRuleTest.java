package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseRollupMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PeriodCloseRollupMaximumRangeRule rule = new PeriodCloseRollupMaximumRangeRule(8.4, 1212.6);
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("x", "y");
        item.setMaximum(1214.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
