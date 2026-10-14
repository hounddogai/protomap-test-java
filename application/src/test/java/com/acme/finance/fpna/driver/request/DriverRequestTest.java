package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverRequestTest {
    @Test
    void startsInIdle() {
        DriverRequest item = DriverRequests.newDriverRequest("code-177", "label-425");
        assertEquals(DriverRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        DriverRequest item = DriverRequests.newDriverRequest("code-177", "label-425");
        try {
            item.moveTo(DriverRequestStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverRequestStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DriverRequest item = DriverRequests.newDriverRequest("code-177", "label-425");
        item.setStatus(DriverRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverRequestStatus.IDLE), "move");
    }
}
