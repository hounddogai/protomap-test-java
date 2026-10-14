package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementProfileTest {
    @Test
    void startsInDraft() {
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("code-907", "label-995");
        assertEquals(RemeasurementProfileStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("code-907", "label-995");
        try {
            item.moveTo(RemeasurementProfileStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementProfileStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("code-907", "label-995");
        item.setStatus(RemeasurementProfileStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementProfileStatus.DRAFT), "move");
    }
}
