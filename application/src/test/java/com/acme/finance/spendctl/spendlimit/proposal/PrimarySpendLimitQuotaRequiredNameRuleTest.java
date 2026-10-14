package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySpendLimitQuotaRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimarySpendLimitQuotaRequiredNameRule rule = new PrimarySpendLimitQuotaRequiredNameRule("primary spend limit quota needs a value");
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
