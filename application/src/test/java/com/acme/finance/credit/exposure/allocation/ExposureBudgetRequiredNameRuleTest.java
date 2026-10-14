package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ExposureBudgetRequiredNameRule rule = new ExposureBudgetRequiredNameRule("exposure budget needs a value");
        ExposureBudget item = ExposureBudgets.newExposureBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
