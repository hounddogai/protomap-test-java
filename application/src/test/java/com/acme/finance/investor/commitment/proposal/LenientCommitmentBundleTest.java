package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCommitmentBundleTest {
    @Test
    void startsInDraft() {
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("code-860", "label-857");
        assertEquals(LenientCommitmentBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("code-860", "label-857");
        try {
            item.moveTo(LenientCommitmentBundleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientCommitmentBundleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("code-860", "label-857");
        item.setStatus(LenientCommitmentBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientCommitmentBundleStatus.DRAFT), "move");
    }
}
