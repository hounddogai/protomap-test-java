package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureAssignmentTest {
    @Test
    void startsInDraft() {
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("code-724", "label-807");
        assertEquals(ExposureAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("code-724", "label-807");
        try {
            item.moveTo(ExposureAssignmentStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureAssignmentStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("code-724", "label-807");
        item.setStatus(ExposureAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureAssignmentStatus.DRAFT), "move");
    }
}
