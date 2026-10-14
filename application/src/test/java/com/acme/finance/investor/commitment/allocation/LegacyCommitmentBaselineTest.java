package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCommitmentBaselineTest {
    @Test
    void startsInNew() {
        LegacyCommitmentBaseline item = LegacyCommitmentBaselines.newLegacyCommitmentBaseline("code-971", "name-969");
        assertEquals(LegacyCommitmentBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LegacyCommitmentBaseline item = LegacyCommitmentBaselines.newLegacyCommitmentBaseline("code-971", "name-969");
        try {
            item.moveTo(LegacyCommitmentBaselineStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyCommitmentBaselineStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyCommitmentBaseline item = LegacyCommitmentBaselines.newLegacyCommitmentBaseline("code-971", "name-969");
        item.setStatus(LegacyCommitmentBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyCommitmentBaselineStatus.NEW), "move");
    }
}
