package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        FallbackReceiptQuotaRequiredGlAccountRule rule = new FallbackReceiptQuotaRequiredGlAccountRule("fallback receipt quota needs this field");
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
