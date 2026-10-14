package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRemeasurementDigestTest {
    @Test
    void startsInPlanned() {
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("code-462", "label-861");
        assertEquals(FallbackRemeasurementDigestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("code-462", "label-861");
        try {
            item.moveTo(FallbackRemeasurementDigestStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackRemeasurementDigestStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackRemeasurementDigest item = FallbackRemeasurementDigests.newFallbackRemeasurementDigest("code-462", "label-861");
        item.setStatus(FallbackRemeasurementDigestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackRemeasurementDigestStatus.PLANNED), "move");
    }
}
