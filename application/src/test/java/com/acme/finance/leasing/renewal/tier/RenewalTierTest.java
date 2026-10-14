package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalTierTest {
    @Test
    void startsInRequested() {
        RenewalTier item = RenewalTiers.newRenewalTier("code-490", "label-632");
        assertEquals(RenewalTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        RenewalTier item = RenewalTiers.newRenewalTier("code-490", "label-632");
        try {
            item.moveTo(RenewalTierStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalTierStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RenewalTier item = RenewalTiers.newRenewalTier("code-490", "label-632");
        item.setStatus(RenewalTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalTierStatus.REQUESTED), "move");
    }
}
