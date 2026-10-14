package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        PrimarySpendLimitQuotaOwnerIdLengthRule rule = new PrimarySpendLimitQuotaOwnerIdLengthRule(3600);
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
