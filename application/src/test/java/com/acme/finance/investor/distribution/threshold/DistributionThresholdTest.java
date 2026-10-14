package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionThresholdTest {
    @Test
    void startsInPlanned() {
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("code-790", "title-76");
        assertEquals(DistributionThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("code-790", "title-76");
        try {
            item.moveTo(DistributionThresholdStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionThresholdStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("code-790", "title-76");
        item.setStatus(DistributionThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionThresholdStatus.PLANNED), "move");
    }
}
