package com.acme.finance.revrec.schedule.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedScheduleSummaryCodeLengthRule rule = new CappedScheduleSummaryCodeLengthRule(3600);
        CappedScheduleSummary item = CappedScheduleSummaries.newCappedScheduleSummary("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
