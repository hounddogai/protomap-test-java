package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantClaimRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CovenantClaimRequiredLabelRule rule = new CovenantClaimRequiredLabelRule("covenant claim needs an entry");
        CovenantClaim item = CovenantClaims.newCovenantClaim("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
