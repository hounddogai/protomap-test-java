package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptPlanNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ReceiptPlanNameLengthRule rule = new ReceiptPlanNameLengthRule(64);
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
