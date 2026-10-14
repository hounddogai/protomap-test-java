package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationQuotaRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ValidationQuotaRequiredRegionRule rule = new ValidationQuotaRequiredRegionRule("validation quota needs an entry");
        ValidationQuota item = ValidationQuotas.newValidationQuota("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
