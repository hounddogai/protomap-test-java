package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRequestMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        ValidationRequestMaximumRangeRule rule = new ValidationRequestMaximumRangeRule(1.4, 2578.3);
        ValidationRequest item = ValidationRequests.newValidationRequest("x", "y");
        item.setMaximum(2579.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
