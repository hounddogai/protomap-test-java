package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualAdjustmentRequiredCodeRule rule = new AccrualAdjustmentRequiredCodeRule("accrual adjustment needs an entry");
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
