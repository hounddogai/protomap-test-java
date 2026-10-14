package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCovenantVarianceTest {
    @Test
    void startsInProposed() {
        LenientCovenantVariance item = LenientCovenantVariances.newLenientCovenantVariance("code-238", "label-178");
        assertEquals(LenientCovenantVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        LenientCovenantVariance item = LenientCovenantVariances.newLenientCovenantVariance("code-238", "label-178");
        try {
            item.moveTo(LenientCovenantVarianceStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCovenantVarianceStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientCovenantVariance item = LenientCovenantVariances.newLenientCovenantVariance("code-238", "label-178");
        item.setStatus(LenientCovenantVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCovenantVarianceStatus.PROPOSED), "move");
    }
}
