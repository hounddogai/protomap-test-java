package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationQuotaNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ValidationQuotaNameLengthRule rule = new ValidationQuotaNameLengthRule(32);
        ValidationQuota item = ValidationQuotas.newValidationQuota("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
