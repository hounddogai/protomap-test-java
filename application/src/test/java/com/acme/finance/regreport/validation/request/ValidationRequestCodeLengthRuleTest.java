package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationRequestCodeLengthRule rule = new ValidationRequestCodeLengthRule(32);
        ValidationRequest item = ValidationRequests.newValidationRequest("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
