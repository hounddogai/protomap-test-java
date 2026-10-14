package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationQuotaLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AmortizationQuotaLabelLengthRule rule = new AmortizationQuotaLabelLengthRule(3600);
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
