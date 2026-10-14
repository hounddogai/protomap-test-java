package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationQuotaTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ValidationQuotaTenorDaysRangeRule rule = new ValidationQuotaTenorDaysRangeRule(120, 86400);
        ValidationQuota item = ValidationQuotas.newValidationQuota("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
