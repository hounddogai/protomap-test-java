package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalExposureEntryTest {
    @Test
    void startsInIdle() {
        GlobalExposureEntry item = GlobalExposureEntries.newGlobalExposureEntry("code-833", "name-310");
        assertEquals(GlobalExposureEntryStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalExposureEntry item = GlobalExposureEntries.newGlobalExposureEntry("code-833", "name-310");
        try {
            item.moveTo(GlobalExposureEntryStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalExposureEntryStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalExposureEntry item = GlobalExposureEntries.newGlobalExposureEntry("code-833", "name-310");
        item.setStatus(GlobalExposureEntryStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalExposureEntryStatus.IDLE), "move");
    }
}
