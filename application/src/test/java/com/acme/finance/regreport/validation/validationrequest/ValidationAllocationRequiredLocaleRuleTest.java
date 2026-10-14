package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationAllocationRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ValidationAllocationRequiredLocaleRule rule = new ValidationAllocationRequiredLocaleRule("validation allocation needs a value");
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
