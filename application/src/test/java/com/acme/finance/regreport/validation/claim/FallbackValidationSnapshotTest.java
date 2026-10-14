package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotTest {
    @Test
    void startsInOpen() {
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("code-946", "title-928");
        assertEquals(FallbackValidationSnapshotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("code-946", "title-928");
        try {
            item.moveTo(FallbackValidationSnapshotStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackValidationSnapshotStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("code-946", "title-928");
        item.setStatus(FallbackValidationSnapshotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackValidationSnapshotStatus.OPEN), "move");
    }
}
