package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleBatchRequiredCodeRule rule = new ScheduleBatchRequiredCodeRule("schedule batch needs this field");
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
