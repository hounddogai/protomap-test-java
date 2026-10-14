package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimarySpendLimitQuotaNameLengthRule rule = new PrimarySpendLimitQuotaNameLengthRule(16);
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
