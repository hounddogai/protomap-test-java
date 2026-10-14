package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseMappingMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PeriodCloseMappingMarginRangeRule rule = new PeriodCloseMappingMarginRangeRule(6.1, 2547.1);
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("x", "y");
        item.setMargin(2548.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
