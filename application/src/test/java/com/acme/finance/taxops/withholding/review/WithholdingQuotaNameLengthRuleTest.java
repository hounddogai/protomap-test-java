package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        WithholdingQuotaNameLengthRule rule = new WithholdingQuotaNameLengthRule(255);
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
