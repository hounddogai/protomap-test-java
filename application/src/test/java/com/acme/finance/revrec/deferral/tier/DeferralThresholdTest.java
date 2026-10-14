package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralThresholdTest {
    @Test
    void startsInRequested() {
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("code-488", "title-430");
        assertEquals(DeferralThresholdStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("code-488", "title-430");
        try {
            item.moveTo(DeferralThresholdStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralThresholdStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DeferralThreshold item = DeferralThresholds.newDeferralThreshold("code-488", "title-430");
        item.setStatus(DeferralThresholdStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralThresholdStatus.REQUESTED), "move");
    }
}
