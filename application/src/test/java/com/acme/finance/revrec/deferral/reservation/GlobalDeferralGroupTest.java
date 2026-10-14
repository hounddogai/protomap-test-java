package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDeferralGroupTest {
    @Test
    void startsInNew() {
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("code-918", "label-87");
        assertEquals(GlobalDeferralGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("code-918", "label-87");
        try {
            item.moveTo(GlobalDeferralGroupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDeferralGroupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalDeferralGroup item = GlobalDeferralGroups.newGlobalDeferralGroup("code-918", "label-87");
        item.setStatus(GlobalDeferralGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDeferralGroupStatus.NEW), "move");
    }
}
