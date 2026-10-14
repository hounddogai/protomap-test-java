package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SpendLimitQuotaNameLengthRule rule = new SpendLimitQuotaNameLengthRule(32);
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
