package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SweepBudgetCodeLengthRule rule = new SweepBudgetCodeLengthRule(80);
        SweepBudget item = SweepBudgets.newSweepBudget("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
