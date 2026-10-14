package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationQuotaLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ValidationQuotaLimitRangeRule rule = new ValidationQuotaLimitRangeRule(32, 64);
        ValidationQuota item = ValidationQuotas.newValidationQuota("x", "y");
        item.setLimit(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
