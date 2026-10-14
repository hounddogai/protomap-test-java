package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualAmortizationClaimTest {
    @Test
    void startsInProposed() {
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("code-993", "label-714");
        assertEquals(ManualAmortizationClaimStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("code-993", "label-714");
        try {
            item.moveTo(ManualAmortizationClaimStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualAmortizationClaimStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ManualAmortizationClaim item = ManualAmortizationClaims.newManualAmortizationClaim("code-993", "label-714");
        item.setStatus(ManualAmortizationClaimStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualAmortizationClaimStatus.PROPOSED), "move");
    }
}
