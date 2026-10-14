package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingEliminationDigestTest {
    @Test
    void startsInNew() {
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("code-609", "title-868");
        assertEquals(RollingEliminationDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("code-609", "title-868");
        try {
            item.moveTo(RollingEliminationDigestStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingEliminationDigestStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingEliminationDigest item = RollingEliminationDigests.newRollingEliminationDigest("code-609", "title-868");
        item.setStatus(RollingEliminationDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingEliminationDigestStatus.NEW), "move");
    }
}
