package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementNoticeTest {
    @Test
    void startsInIdle() {
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("code-485", "name-562");
        assertEquals(RemeasurementNoticeStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("code-485", "name-562");
        try {
            item.moveTo(RemeasurementNoticeStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementNoticeStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("code-485", "name-562");
        item.setStatus(RemeasurementNoticeStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementNoticeStatus.IDLE), "move");
    }
}
