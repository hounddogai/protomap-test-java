package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralRecordTest {
    @Test
    void startsInIdle() {
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("code-318", "title-240");
        assertEquals(CappedDeferralRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("code-318", "title-240");
        try {
            item.moveTo(CappedDeferralRecordStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDeferralRecordStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("code-318", "title-240");
        item.setStatus(CappedDeferralRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDeferralRecordStatus.IDLE), "move");
    }
}
