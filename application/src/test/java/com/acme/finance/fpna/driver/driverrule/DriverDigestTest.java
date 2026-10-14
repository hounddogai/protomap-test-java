package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverDigestTest {
    @Test
    void startsInIdle() {
        DriverDigest item = DriverDigests.newDriverDigest("code-594", "label-78");
        assertEquals(DriverDigestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DriverDigest item = DriverDigests.newDriverDigest("code-594", "label-78");
        try {
            item.moveTo(DriverDigestStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverDigestStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DriverDigest item = DriverDigests.newDriverDigest("code-594", "label-78");
        item.setStatus(DriverDigestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverDigestStatus.IDLE), "move");
    }
}
