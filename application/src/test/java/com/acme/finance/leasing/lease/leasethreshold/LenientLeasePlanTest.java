package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientLeasePlanTest {
    @Test
    void startsInIdle() {
        LenientLeasePlan item = LenientLeasePlans.newLenientLeasePlan("code-461", "name-261");
        assertEquals(LenientLeasePlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        LenientLeasePlan item = LenientLeasePlans.newLenientLeasePlan("code-461", "name-261");
        try {
            item.moveTo(LenientLeasePlanStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientLeasePlanStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LenientLeasePlan item = LenientLeasePlans.newLenientLeasePlan("code-461", "name-261");
        item.setStatus(LenientLeasePlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientLeasePlanStatus.IDLE), "move");
    }
}
