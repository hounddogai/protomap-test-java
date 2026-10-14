package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationBundleTest {
    @Test
    void startsInOpen() {
        EliminationBundle item = EliminationBundles.newEliminationBundle("code-572", "title-380");
        assertEquals(EliminationBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        EliminationBundle item = EliminationBundles.newEliminationBundle("code-572", "title-380");
        try {
            item.moveTo(EliminationBundleStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationBundleStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        EliminationBundle item = EliminationBundles.newEliminationBundle("code-572", "title-380");
        item.setStatus(EliminationBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationBundleStatus.OPEN), "move");
    }
}
