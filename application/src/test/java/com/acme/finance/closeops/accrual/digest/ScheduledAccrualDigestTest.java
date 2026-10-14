package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAccrualDigestTest {
    @Test
    void startsInRequested() {
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("code-338", "label-143");
        assertEquals(ScheduledAccrualDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("code-338", "label-143");
        try {
            item.moveTo(ScheduledAccrualDigestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledAccrualDigestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("code-338", "label-143");
        item.setStatus(ScheduledAccrualDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledAccrualDigestStatus.REQUESTED), "move");
    }
}
