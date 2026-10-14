package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalValidationClaimRequiredLabelRule rule = new GlobalValidationClaimRequiredLabelRule("global validation claim needs this field");
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
