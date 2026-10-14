package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureRollupTest {
    @Test
    void startsInPlanned() {
        ExposureRollup item = ExposureRollups.newExposureRollup("code-515", "label-41");
        assertEquals(ExposureRollupStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ExposureRollup item = ExposureRollups.newExposureRollup("code-515", "label-41");
        try {
            item.moveTo(ExposureRollupStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureRollupStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ExposureRollup item = ExposureRollups.newExposureRollup("code-515", "label-41");
        item.setStatus(ExposureRollupStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureRollupStatus.PLANNED), "move");
    }
}
