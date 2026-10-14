package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRollupTest {
    @Test
    void startsInDraft() {
        DeferralRollup item = DeferralRollups.newDeferralRollup("code-557", "label-563");
        assertEquals(DeferralRollupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        DeferralRollup item = DeferralRollups.newDeferralRollup("code-557", "label-563");
        try {
            item.moveTo(DeferralRollupStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralRollupStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DeferralRollup item = DeferralRollups.newDeferralRollup("code-557", "label-563");
        item.setStatus(DeferralRollupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralRollupStatus.DRAFT), "move");
    }
}
