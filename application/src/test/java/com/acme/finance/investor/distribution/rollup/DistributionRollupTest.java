package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionRollupTest {
    @Test
    void startsInPlanned() {
        DistributionRollup item = DistributionRollups.newDistributionRollup("code-656", "label-740");
        assertEquals(DistributionRollupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DistributionRollup item = DistributionRollups.newDistributionRollup("code-656", "label-740");
        try {
            item.moveTo(DistributionRollupStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionRollupStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DistributionRollup item = DistributionRollups.newDistributionRollup("code-656", "label-740");
        item.setStatus(DistributionRollupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionRollupStatus.PLANNED), "move");
    }
}
