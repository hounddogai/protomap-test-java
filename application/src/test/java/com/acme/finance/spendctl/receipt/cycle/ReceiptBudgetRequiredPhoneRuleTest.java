package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptBudgetRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        ReceiptBudgetRequiredPhoneRule rule = new ReceiptBudgetRequiredPhoneRule("receipt budget needs this field");
        ReceiptBudget item = ReceiptBudgets.newReceiptBudget("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
