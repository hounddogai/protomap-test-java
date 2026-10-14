package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationRequestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ValidationRequestExposureRangeRule rule = new ValidationRequestExposureRangeRule(9.0, 443.0);
        ValidationRequest item = ValidationRequests.newValidationRequest("x", "y");
        item.setExposure(444.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
