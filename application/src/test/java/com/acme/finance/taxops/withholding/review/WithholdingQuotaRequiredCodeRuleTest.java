package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingQuotaRequiredCodeRule rule = new WithholdingQuotaRequiredCodeRule("withholding quota needs a value");
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
