package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionBudgetRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        PlanVersionBudgetRequiredInvoiceRefRule rule = new PlanVersionBudgetRequiredInvoiceRefRule("plan version budget needs an entry");
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
