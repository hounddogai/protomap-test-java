package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationAllocationAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ValidationAllocationAmountRangeRule rule = new ValidationAllocationAmountRangeRule(2.7, 1960.1);
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("x", "y");
        item.setAmount(1961.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
