package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationQuotaEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        AmortizationQuotaEndsAtRangeRule rule = new AmortizationQuotaEndsAtRangeRule(80, 80);
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
