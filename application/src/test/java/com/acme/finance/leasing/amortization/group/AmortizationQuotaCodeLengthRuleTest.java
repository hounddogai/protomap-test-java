package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationQuotaCodeLengthRule rule = new AmortizationQuotaCodeLengthRule(3600);
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
