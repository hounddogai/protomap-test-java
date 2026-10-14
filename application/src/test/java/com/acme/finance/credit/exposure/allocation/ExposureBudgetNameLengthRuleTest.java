package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ExposureBudgetNameLengthRule rule = new ExposureBudgetNameLengthRule(32);
        ExposureBudget item = ExposureBudgets.newExposureBudget("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
