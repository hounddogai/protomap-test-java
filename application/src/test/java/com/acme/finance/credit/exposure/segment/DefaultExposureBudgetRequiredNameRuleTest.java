package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultExposureBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        DefaultExposureBudgetRequiredNameRule rule = new DefaultExposureBudgetRequiredNameRule("default exposure budget needs a value");
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
