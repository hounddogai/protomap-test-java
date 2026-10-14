package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedExposureRecordTest {
    @Test
    void startsInOpen() {
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("code-523", "name-500");
        assertEquals(CappedExposureRecordStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("code-523", "name-500");
        try {
            item.moveTo(CappedExposureRecordStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedExposureRecordStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("code-523", "name-500");
        item.setStatus(CappedExposureRecordStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedExposureRecordStatus.OPEN), "move");
    }
}
