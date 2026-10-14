package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationClaimTest {
    @Test
    void startsInCreated() {
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("code-60", "label-826");
        assertEquals(AmortizationClaimStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("code-60", "label-826");
        try {
            item.moveTo(AmortizationClaimStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationClaimStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AmortizationClaim item = AmortizationClaims.newAmortizationClaim("code-60", "label-826");
        item.setStatus(AmortizationClaimStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationClaimStatus.CREATED), "move");
    }
}
