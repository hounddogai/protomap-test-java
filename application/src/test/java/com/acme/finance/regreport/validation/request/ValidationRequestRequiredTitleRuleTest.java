package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ValidationRequestRequiredTitleRule rule = new ValidationRequestRequiredTitleRule("validation request needs a value");
        ValidationRequest item = ValidationRequests.newValidationRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
