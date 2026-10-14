package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTierTest {
    @Test
    void startsInNew() {
        LeaseTier item = LeaseTiers.newLeaseTier("code-285", "label-467");
        assertEquals(LeaseTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        LeaseTier item = LeaseTiers.newLeaseTier("code-285", "label-467");
        try {
            item.moveTo(LeaseTierStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseTierStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LeaseTier item = LeaseTiers.newLeaseTier("code-285", "label-467");
        item.setStatus(LeaseTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseTierStatus.NEW), "move");
    }
}
