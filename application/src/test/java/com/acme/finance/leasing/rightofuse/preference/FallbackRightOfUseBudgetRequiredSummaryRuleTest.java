package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        FallbackRightOfUseBudgetRequiredSummaryRule rule = new FallbackRightOfUseBudgetRequiredSummaryRule("fallback right of use budget needs an entry");
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
