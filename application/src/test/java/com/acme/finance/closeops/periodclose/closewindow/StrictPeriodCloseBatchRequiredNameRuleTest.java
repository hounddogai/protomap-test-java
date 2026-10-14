package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StrictPeriodCloseBatchRequiredNameRule rule = new StrictPeriodCloseBatchRequiredNameRule("strict period close batch needs an entry");
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
