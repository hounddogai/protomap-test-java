package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ExposureBudgetRequiredCodeRule rule = new ExposureBudgetRequiredCodeRule("exposure budget needs this field");
        ExposureBudget item = ExposureBudgets.newExposureBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
