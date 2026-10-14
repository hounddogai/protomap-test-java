package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRequestDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ValidationRequestDescriptionLengthRule rule = new ValidationRequestDescriptionLengthRule(86400);
        ValidationRequest item = ValidationRequests.newValidationRequest("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
