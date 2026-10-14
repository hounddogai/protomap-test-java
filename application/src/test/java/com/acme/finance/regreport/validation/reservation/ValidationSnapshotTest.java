package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationSnapshotTest {
    @Test
    void startsInPlanned() {
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("code-236", "title-346");
        assertEquals(ValidationSnapshotStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("code-236", "title-346");
        try {
            item.moveTo(ValidationSnapshotStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationSnapshotStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("code-236", "title-346");
        item.setStatus(ValidationSnapshotStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationSnapshotStatus.PLANNED), "move");
    }
}
