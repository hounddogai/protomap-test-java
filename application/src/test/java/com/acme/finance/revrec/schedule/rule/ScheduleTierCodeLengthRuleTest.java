package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleTierCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduleTierCodeLengthRule rule = new ScheduleTierCodeLengthRule(80);
        ScheduleTier item = ScheduleTiers.newScheduleTier("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
