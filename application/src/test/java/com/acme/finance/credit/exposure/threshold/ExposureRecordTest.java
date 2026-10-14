package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureRecordTest {
    @Test
    void startsInIdle() {
        ExposureRecord item = ExposureRecords.newExposureRecord("code-8", "label-177");
        assertEquals(ExposureRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ExposureRecord item = ExposureRecords.newExposureRecord("code-8", "label-177");
        try {
            item.moveTo(ExposureRecordStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureRecordStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ExposureRecord item = ExposureRecords.newExposureRecord("code-8", "label-177");
        item.setStatus(ExposureRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureRecordStatus.IDLE), "move");
    }
}
