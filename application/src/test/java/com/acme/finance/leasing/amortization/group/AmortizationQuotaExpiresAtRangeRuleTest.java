package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationQuotaExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        AmortizationQuotaExpiresAtRangeRule rule = new AmortizationQuotaExpiresAtRangeRule(3600, 86400);
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
