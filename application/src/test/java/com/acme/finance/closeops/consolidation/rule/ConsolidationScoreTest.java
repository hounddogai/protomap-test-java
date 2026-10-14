package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationScoreTest {
    @Test
    void startsInRequested() {
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("code-522", "name-548");
        assertEquals(ConsolidationScoreStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("code-522", "name-548");
        try {
            item.moveTo(ConsolidationScoreStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationScoreStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("code-522", "name-548");
        item.setStatus(ConsolidationScoreStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationScoreStatus.REQUESTED), "move");
    }
}
