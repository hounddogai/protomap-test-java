package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationClaimNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        LenientAmortizationClaimNotesLengthRule rule = new LenientAmortizationClaimNotesLengthRule(32);
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("x", "y");
        item.setNotes("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
