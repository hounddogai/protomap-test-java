package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationClaimLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        EliminationClaimLocaleLengthRule rule = new EliminationClaimLocaleLengthRule(64);
        EliminationClaim item = EliminationClaims.newEliminationClaim("x", "y");
        item.setLocale("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
