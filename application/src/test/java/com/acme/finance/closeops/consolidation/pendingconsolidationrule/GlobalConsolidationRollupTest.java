package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalConsolidationRollupTest {
    @Test
    void startsInOpen() {
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("code-194", "title-918");
        assertEquals(GlobalConsolidationRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("code-194", "title-918");
        try {
            item.moveTo(GlobalConsolidationRollupStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalConsolidationRollupStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalConsolidationRollup item = GlobalConsolidationRollups.newGlobalConsolidationRollup("code-194", "title-918");
        item.setStatus(GlobalConsolidationRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalConsolidationRollupStatus.OPEN), "move");
    }
}
