package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        FallbackReceiptQuotaGlAccountLengthRule rule = new FallbackReceiptQuotaGlAccountLengthRule(86400);
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
