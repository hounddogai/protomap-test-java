package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingExposureSegmentTest {
    @Test
    void startsInCreated() {
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("code-406", "label-307");
        assertEquals(RollingExposureSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("code-406", "label-307");
        try {
            item.moveTo(RollingExposureSegmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingExposureSegmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("code-406", "label-307");
        item.setStatus(RollingExposureSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingExposureSegmentStatus.CREATED), "move");
    }
}
