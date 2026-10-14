package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementDraftTest {
    @Test
    void startsInPlanned() {
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("code-782", "name-554");
        assertEquals(RemeasurementDraftStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("code-782", "name-554");
        try {
            item.moveTo(RemeasurementDraftStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementDraftStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("code-782", "name-554");
        item.setStatus(RemeasurementDraftStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementDraftStatus.PLANNED), "move");
    }
}
