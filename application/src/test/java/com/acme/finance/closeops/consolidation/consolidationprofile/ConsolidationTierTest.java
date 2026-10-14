package com.acme.finance.closeops.consolidation.consolidationprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationTierTest {
    @Test
    void startsInProposed() {
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("code-769", "name-461");
        assertEquals(ConsolidationTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("code-769", "name-461");
        try {
            item.moveTo(ConsolidationTierStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationTierStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ConsolidationTier item = ConsolidationTiers.newConsolidationTier("code-769", "name-461");
        item.setStatus(ConsolidationTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationTierStatus.PROPOSED), "move");
    }
}
