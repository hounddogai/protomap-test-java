package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLeaseBaselineTest {
    @Test
    void startsInNew() {
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("code-216", "title-766");
        assertEquals(StrictLeaseBaselineStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("code-216", "title-766");
        try {
            item.moveTo(StrictLeaseBaselineStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictLeaseBaselineStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("code-216", "title-766");
        item.setStatus(StrictLeaseBaselineStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictLeaseBaselineStatus.NEW), "move");
    }
}
