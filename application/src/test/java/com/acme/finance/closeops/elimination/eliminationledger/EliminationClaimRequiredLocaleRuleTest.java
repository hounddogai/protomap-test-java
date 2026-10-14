package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationClaimRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        EliminationClaimRequiredLocaleRule rule = new EliminationClaimRequiredLocaleRule("elimination claim needs a value");
        EliminationClaim item = EliminationClaims.newEliminationClaim("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
