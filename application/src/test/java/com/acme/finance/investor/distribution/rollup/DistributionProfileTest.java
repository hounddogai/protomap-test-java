package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionProfileTest {
    @Test
    void startsInPlanned() {
        DistributionProfile item = DistributionProfiles.newDistributionProfile("code-354", "label-494");
        assertEquals(DistributionProfileStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        DistributionProfile item = DistributionProfiles.newDistributionProfile("code-354", "label-494");
        try {
            item.moveTo(DistributionProfileStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionProfileStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DistributionProfile item = DistributionProfiles.newDistributionProfile("code-354", "label-494");
        item.setStatus(DistributionProfileStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionProfileStatus.PLANNED), "move");
    }
}
