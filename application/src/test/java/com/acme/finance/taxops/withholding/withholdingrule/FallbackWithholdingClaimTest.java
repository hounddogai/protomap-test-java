package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackWithholdingClaimTest {
    @Test
    void startsInRequested() {
        FallbackWithholdingClaim item = FallbackWithholdingClaims.newFallbackWithholdingClaim("code-701", "name-286");
        assertEquals(FallbackWithholdingClaimStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FallbackWithholdingClaim item = FallbackWithholdingClaims.newFallbackWithholdingClaim("code-701", "name-286");
        try {
            item.moveTo(FallbackWithholdingClaimStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackWithholdingClaimStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackWithholdingClaim item = FallbackWithholdingClaims.newFallbackWithholdingClaim("code-701", "name-286");
        item.setStatus(FallbackWithholdingClaimStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackWithholdingClaimStatus.REQUESTED), "move");
    }
}
