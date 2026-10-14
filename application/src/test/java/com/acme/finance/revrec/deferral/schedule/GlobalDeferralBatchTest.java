package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDeferralBatchTest {
    @Test
    void startsInProposed() {
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("code-148", "label-427");
        assertEquals(GlobalDeferralBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("code-148", "label-427");
        try {
            item.moveTo(GlobalDeferralBatchStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDeferralBatchStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalDeferralBatch item = GlobalDeferralBatches.newGlobalDeferralBatch("code-148", "label-427");
        item.setStatus(GlobalDeferralBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDeferralBatchStatus.PROPOSED), "move");
    }
}
