package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        FallbackRightOfUseBudgetSummaryLengthRule rule = new FallbackRightOfUseBudgetSummaryLengthRule(64);
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("x", "y");
        item.setSummary("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
