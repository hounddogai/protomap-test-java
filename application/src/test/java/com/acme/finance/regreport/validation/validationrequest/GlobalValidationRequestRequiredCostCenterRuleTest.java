package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationRequestRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        GlobalValidationRequestRequiredCostCenterRule rule = new GlobalValidationRequestRequiredCostCenterRule("global validation request needs this field");
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
