package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalValidationRequestRequiredCodeRule rule = new GlobalValidationRequestRequiredCodeRule("global validation request needs a value");
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
