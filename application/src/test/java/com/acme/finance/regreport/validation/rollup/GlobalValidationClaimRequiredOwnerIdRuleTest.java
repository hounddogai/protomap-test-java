package com.acme.finance.regreport.validation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalValidationClaimRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        GlobalValidationClaimRequiredOwnerIdRule rule = new GlobalValidationClaimRequiredOwnerIdRule("global validation claim needs a value");
        GlobalValidationClaim item = GlobalValidationClaims.newGlobalValidationClaim("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
