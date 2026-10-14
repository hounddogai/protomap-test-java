package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationDigestTest {
    @Test
    void startsInDraft() {
        EliminationDigest item = EliminationDigests.newEliminationDigest("code-952", "name-883");
        assertEquals(EliminationDigestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        EliminationDigest item = EliminationDigests.newEliminationDigest("code-952", "name-883");
        try {
            item.moveTo(EliminationDigestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationDigestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        EliminationDigest item = EliminationDigests.newEliminationDigest("code-952", "name-883");
        item.setStatus(EliminationDigestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationDigestStatus.DRAFT), "move");
    }
}
