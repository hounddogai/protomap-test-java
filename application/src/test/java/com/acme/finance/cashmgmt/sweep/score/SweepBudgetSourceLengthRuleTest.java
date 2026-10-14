package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SweepBudgetSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        SweepBudgetSourceLengthRule rule = new SweepBudgetSourceLengthRule(255);
        SweepBudget item = SweepBudgets.newSweepBudget("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
