package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupTest {
    @Test
    void startsInOpen() {
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("code-360", "label-424");
        assertEquals(LenientRemeasurementRollupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("code-360", "label-424");
        try {
            item.moveTo(LenientRemeasurementRollupStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientRemeasurementRollupStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("code-360", "label-424");
        item.setStatus(LenientRemeasurementRollupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientRemeasurementRollupStatus.OPEN), "move");
    }
}
