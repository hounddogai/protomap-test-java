package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackReceiptQuotaRequiredCodeRule rule = new FallbackReceiptQuotaRequiredCodeRule("fallback receipt quota needs this field");
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
