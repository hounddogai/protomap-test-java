package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingQuotaEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        WithholdingQuotaEndsAtRangeRule rule = new WithholdingQuotaEndsAtRangeRule(16, 1000);
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
