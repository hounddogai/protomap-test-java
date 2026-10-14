package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioBudgetInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ScenarioBudgetInvoiceRefLengthRule rule = new ScenarioBudgetInvoiceRefLengthRule(64);
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("x", "y");
        item.setInvoiceRef("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
