package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalValidationRequestRequiredTitleRule rule = new GlobalValidationRequestRequiredTitleRule("global validation request needs an entry");
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
