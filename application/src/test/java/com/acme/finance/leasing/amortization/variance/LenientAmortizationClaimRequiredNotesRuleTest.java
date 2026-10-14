package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationClaimRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        LenientAmortizationClaimRequiredNotesRule rule = new LenientAmortizationClaimRequiredNotesRule("lenient amortization claim needs an entry");
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
