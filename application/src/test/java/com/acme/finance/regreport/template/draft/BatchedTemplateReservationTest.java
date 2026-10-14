package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTemplateReservationTest {
    @Test
    void startsInOpen() {
        BatchedTemplateReservation item = BatchedTemplateReservations.newBatchedTemplateReservation("code-30", "name-124");
        assertEquals(BatchedTemplateReservationStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        BatchedTemplateReservation item = BatchedTemplateReservations.newBatchedTemplateReservation("code-30", "name-124");
        try {
            item.moveTo(BatchedTemplateReservationStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedTemplateReservationStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        BatchedTemplateReservation item = BatchedTemplateReservations.newBatchedTemplateReservation("code-30", "name-124");
        item.setStatus(BatchedTemplateReservationStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedTemplateReservationStatus.OPEN), "move");
    }
}
