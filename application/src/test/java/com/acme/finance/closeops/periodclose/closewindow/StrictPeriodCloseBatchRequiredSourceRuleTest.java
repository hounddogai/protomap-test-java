package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        StrictPeriodCloseBatchRequiredSourceRule rule = new StrictPeriodCloseBatchRequiredSourceRule("strict period close batch needs this field");
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
