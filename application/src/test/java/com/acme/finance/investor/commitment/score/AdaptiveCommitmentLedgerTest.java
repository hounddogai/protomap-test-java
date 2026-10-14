package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentLedgerTest {
    @Test
    void startsInProposed() {
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("code-943", "label-434");
        assertEquals(AdaptiveCommitmentLedgerStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("code-943", "label-434");
        try {
            item.moveTo(AdaptiveCommitmentLedgerStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCommitmentLedgerStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("code-943", "label-434");
        item.setStatus(AdaptiveCommitmentLedgerStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCommitmentLedgerStatus.PROPOSED), "move");
    }
}
