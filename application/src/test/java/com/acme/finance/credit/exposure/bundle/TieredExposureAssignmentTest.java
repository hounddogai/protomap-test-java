package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredExposureAssignmentTest {
    @Test
    void startsInPlanned() {
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("code-823", "title-811");
        assertEquals(TieredExposureAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("code-823", "title-811");
        try {
            item.moveTo(TieredExposureAssignmentStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredExposureAssignmentStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("code-823", "title-811");
        item.setStatus(TieredExposureAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredExposureAssignmentStatus.PLANNED), "move");
    }
}
