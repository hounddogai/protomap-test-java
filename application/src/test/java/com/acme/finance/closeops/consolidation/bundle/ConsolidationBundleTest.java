package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationBundleTest {
    @Test
    void startsInPlanned() {
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("code-842", "title-163");
        assertEquals(ConsolidationBundleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("code-842", "title-163");
        try {
            item.moveTo(ConsolidationBundleStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationBundleStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ConsolidationBundle item = ConsolidationBundles.newConsolidationBundle("code-842", "title-163");
        item.setStatus(ConsolidationBundleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationBundleStatus.PLANNED), "move");
    }
}
