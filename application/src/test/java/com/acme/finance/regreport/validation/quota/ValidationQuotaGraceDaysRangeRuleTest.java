package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationQuotaGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ValidationQuotaGraceDaysRangeRule rule = new ValidationQuotaGraceDaysRangeRule(120, 3600);
        ValidationQuota item = ValidationQuotas.newValidationQuota("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
