package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientAmortizationClaimTest {
    @Test
    void startsInDraft() {
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("code-986", "label-632");
        assertEquals(LenientAmortizationClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("code-986", "label-632");
        try {
            item.moveTo(LenientAmortizationClaimStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientAmortizationClaimStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientAmortizationClaim item = LenientAmortizationClaims.newLenientAmortizationClaim("code-986", "label-632");
        item.setStatus(LenientAmortizationClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientAmortizationClaimStatus.DRAFT), "move");
    }
}
