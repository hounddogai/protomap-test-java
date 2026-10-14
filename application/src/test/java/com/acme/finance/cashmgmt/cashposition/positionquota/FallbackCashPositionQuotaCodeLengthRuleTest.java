package com.acme.finance.cashmgmt.cashposition.positionquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCashPositionQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackCashPositionQuotaCodeLengthRule rule = new FallbackCashPositionQuotaCodeLengthRule(120);
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
