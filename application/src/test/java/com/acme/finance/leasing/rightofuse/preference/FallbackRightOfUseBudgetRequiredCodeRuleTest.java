package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackRightOfUseBudgetRequiredCodeRule rule = new FallbackRightOfUseBudgetRequiredCodeRule("fallback right of use budget needs a value");
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
