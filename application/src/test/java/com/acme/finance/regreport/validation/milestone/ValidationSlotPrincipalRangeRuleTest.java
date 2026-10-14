package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationSlotPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ValidationSlotPrincipalRangeRule rule = new ValidationSlotPrincipalRangeRule(8.7, 2028.8);
        ValidationSlot item = ValidationSlots.newValidationSlot("x", "y");
        item.setPrincipal(2030.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
