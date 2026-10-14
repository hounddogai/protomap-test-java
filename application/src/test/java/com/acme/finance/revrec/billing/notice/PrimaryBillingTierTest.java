package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingTierTest {
    @Test
    void startsInRequested() {
        PrimaryBillingTier item = PrimaryBillingTiers.newPrimaryBillingTier("code-854", "title-370");
        assertEquals(PrimaryBillingTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PrimaryBillingTier item = PrimaryBillingTiers.newPrimaryBillingTier("code-854", "title-370");
        try {
            item.moveTo(PrimaryBillingTierStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryBillingTierStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PrimaryBillingTier item = PrimaryBillingTiers.newPrimaryBillingTier("code-854", "title-370");
        item.setStatus(PrimaryBillingTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryBillingTierStatus.REQUESTED), "move");
    }
}
