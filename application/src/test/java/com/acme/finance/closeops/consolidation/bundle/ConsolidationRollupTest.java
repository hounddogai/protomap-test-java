package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRollupTest {
    @Test
    void startsInOpen() {
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("code-792", "label-107");
        assertEquals(ConsolidationRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("code-792", "label-107");
        try {
            item.moveTo(ConsolidationRollupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationRollupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("code-792", "label-107");
        item.setStatus(ConsolidationRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationRollupStatus.OPEN), "move");
    }
}
