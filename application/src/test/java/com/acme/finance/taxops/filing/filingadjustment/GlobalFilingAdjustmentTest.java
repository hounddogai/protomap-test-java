package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingAdjustmentTest {
    @Test
    void startsInIdle() {
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("code-925", "title-240");
        assertEquals(GlobalFilingAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("code-925", "title-240");
        try {
            item.moveTo(GlobalFilingAdjustmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFilingAdjustmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalFilingAdjustment item = GlobalFilingAdjustments.newGlobalFilingAdjustment("code-925", "title-240");
        item.setStatus(GlobalFilingAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFilingAdjustmentStatus.IDLE), "move");
    }
}
