package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationClaimCodeLengthRule rule = new EliminationClaimCodeLengthRule(255);
        EliminationClaim item = EliminationClaims.newEliminationClaim("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
