package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralOverrideTest {
    @Test
    void startsInRequested() {
        DeferralOverride item = DeferralOverrides.newDeferralOverride("code-743", "label-202");
        assertEquals(DeferralOverrideStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        DeferralOverride item = DeferralOverrides.newDeferralOverride("code-743", "label-202");
        try {
            item.moveTo(DeferralOverrideStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralOverrideStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        DeferralOverride item = DeferralOverrides.newDeferralOverride("code-743", "label-202");
        item.setStatus(DeferralOverrideStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralOverrideStatus.REQUESTED), "move");
    }
}
