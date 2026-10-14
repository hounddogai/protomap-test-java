package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingQuotaCodeLengthRule rule = new WithholdingQuotaCodeLengthRule(16);
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
