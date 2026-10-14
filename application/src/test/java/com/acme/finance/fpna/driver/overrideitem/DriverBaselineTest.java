package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverBaselineTest {
    @Test
    void startsInNew() {
        DriverBaseline item = DriverBaselines.newDriverBaseline("code-987", "title-967");
        assertEquals(DriverBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        DriverBaseline item = DriverBaselines.newDriverBaseline("code-987", "title-967");
        try {
            item.moveTo(DriverBaselineStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverBaselineStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DriverBaseline item = DriverBaselines.newDriverBaseline("code-987", "title-967");
        item.setStatus(DriverBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverBaselineStatus.NEW), "move");
    }
}
