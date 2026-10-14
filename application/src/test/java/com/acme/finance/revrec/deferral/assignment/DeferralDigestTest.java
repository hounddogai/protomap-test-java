package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralDigestTest {
    @Test
    void startsInRequested() {
        DeferralDigest item = DeferralDigests.newDeferralDigest("code-849", "name-987");
        assertEquals(DeferralDigestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        DeferralDigest item = DeferralDigests.newDeferralDigest("code-849", "name-987");
        try {
            item.moveTo(DeferralDigestStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralDigestStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DeferralDigest item = DeferralDigests.newDeferralDigest("code-849", "name-987");
        item.setStatus(DeferralDigestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralDigestStatus.REQUESTED), "move");
    }
}
