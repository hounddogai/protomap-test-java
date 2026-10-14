package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingNavDigestTest {
    @Test
    void startsInRequested() {
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("code-967", "label-272");
        assertEquals(RollingNavDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("code-967", "label-272");
        try {
            item.moveTo(RollingNavDigestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingNavDigestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("code-967", "label-272");
        item.setStatus(RollingNavDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingNavDigestStatus.REQUESTED), "move");
    }
}
