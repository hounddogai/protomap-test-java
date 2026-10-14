package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRollupTest {
    @Test
    void startsInProposed() {
        RemeasurementRollup item = RemeasurementRollups.newRemeasurementRollup("code-312", "title-695");
        assertEquals(RemeasurementRollupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        RemeasurementRollup item = RemeasurementRollups.newRemeasurementRollup("code-312", "title-695");
        try {
            item.moveTo(RemeasurementRollupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementRollupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RemeasurementRollup item = RemeasurementRollups.newRemeasurementRollup("code-312", "title-695");
        item.setStatus(RemeasurementRollupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementRollupStatus.PROPOSED), "move");
    }
}
