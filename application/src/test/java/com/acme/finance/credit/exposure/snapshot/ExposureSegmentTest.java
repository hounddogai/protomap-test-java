package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureSegmentTest {
    @Test
    void startsInCreated() {
        ExposureSegment item = ExposureSegments.newExposureSegment("code-44", "label-267");
        assertEquals(ExposureSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ExposureSegment item = ExposureSegments.newExposureSegment("code-44", "label-267");
        try {
            item.moveTo(ExposureSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ExposureSegment item = ExposureSegments.newExposureSegment("code-44", "label-267");
        item.setStatus(ExposureSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureSegmentStatus.CREATED), "move");
    }
}
