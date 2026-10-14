package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        PrimarySpendLimitQuotaRequiredOwnerIdRule rule = new PrimarySpendLimitQuotaRequiredOwnerIdRule("primary spend limit quota needs this field");
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
