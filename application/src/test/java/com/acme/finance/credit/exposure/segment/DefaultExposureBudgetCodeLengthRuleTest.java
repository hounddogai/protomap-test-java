package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultExposureBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultExposureBudgetCodeLengthRule rule = new DefaultExposureBudgetCodeLengthRule(3600);
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
