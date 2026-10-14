package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictPeriodCloseBatchRequiredCodeRule rule = new StrictPeriodCloseBatchRequiredCodeRule("strict period close batch needs a value");
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
