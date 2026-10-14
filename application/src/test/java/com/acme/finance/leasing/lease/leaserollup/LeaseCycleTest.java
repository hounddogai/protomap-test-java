package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseCycleTest {
    @Test
    void startsInDraft() {
        LeaseCycle item = LeaseCycles.newLeaseCycle("code-495", "name-606");
        assertEquals(LeaseCycleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        LeaseCycle item = LeaseCycles.newLeaseCycle("code-495", "name-606");
        try {
            item.moveTo(LeaseCycleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseCycleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        LeaseCycle item = LeaseCycles.newLeaseCycle("code-495", "name-606");
        item.setStatus(LeaseCycleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseCycleStatus.DRAFT), "move");
    }
}
