package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitQuotaRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SpendLimitQuotaRequiredNameRule rule = new SpendLimitQuotaRequiredNameRule("spend limit quota needs a value");
        SpendLimitQuota item = SpendLimitQuotas.newSpendLimitQuota("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
