package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationVarianceTest {
    @Test
    void startsInPlanned() {
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("code-286", "label-368");
        assertEquals(ConsolidationVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("code-286", "label-368");
        try {
            item.moveTo(ConsolidationVarianceStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationVarianceStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ConsolidationVariance item = ConsolidationVariances.newConsolidationVariance("code-286", "label-368");
        item.setStatus(ConsolidationVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationVarianceStatus.PLANNED), "move");
    }
}
