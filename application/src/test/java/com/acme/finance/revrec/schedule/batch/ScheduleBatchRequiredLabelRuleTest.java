package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleBatchRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduleBatchRequiredLabelRule rule = new ScheduleBatchRequiredLabelRule("schedule batch needs this field");
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
