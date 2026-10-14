package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallQuotaCodeLengthRule rule = new CapitalCallQuotaCodeLengthRule(255);
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
