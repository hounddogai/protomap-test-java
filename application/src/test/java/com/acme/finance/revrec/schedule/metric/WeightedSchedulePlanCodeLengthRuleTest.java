package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSchedulePlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedSchedulePlanCodeLengthRule rule = new WeightedSchedulePlanCodeLengthRule(64);
        WeightedSchedulePlan item = WeightedSchedulePlans.newWeightedSchedulePlan("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
