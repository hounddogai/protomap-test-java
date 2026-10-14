package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualAdjustmentRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        AccrualAdjustmentRequiredGlAccountRule rule = new AccrualAdjustmentRequiredGlAccountRule("accrual adjustment needs an entry");
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
