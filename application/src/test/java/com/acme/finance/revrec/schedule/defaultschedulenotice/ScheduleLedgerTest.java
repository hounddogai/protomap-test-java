package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleLedgerTest {
    @Test
    void startsInIdle() {
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("code-918", "label-312");
        assertEquals(ScheduleLedgerStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("code-918", "label-312");
        try {
            item.moveTo(ScheduleLedgerStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleLedgerStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("code-918", "label-312");
        item.setStatus(ScheduleLedgerStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleLedgerStatus.IDLE), "move");
    }
}
