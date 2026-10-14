package com.acme.finance.investor.capitalcall.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCapitalCallOverrideTest {
    @Test
    void startsInIdle() {
        StrictCapitalCallOverride item = StrictCapitalCallOverrides.newStrictCapitalCallOverride("code-188", "label-101");
        assertEquals(StrictCapitalCallOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StrictCapitalCallOverride item = StrictCapitalCallOverrides.newStrictCapitalCallOverride("code-188", "label-101");
        try {
            item.moveTo(StrictCapitalCallOverrideStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictCapitalCallOverrideStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictCapitalCallOverride item = StrictCapitalCallOverrides.newStrictCapitalCallOverride("code-188", "label-101");
        item.setStatus(StrictCapitalCallOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictCapitalCallOverrideStatus.IDLE), "move");
    }
}
