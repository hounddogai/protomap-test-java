package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralSegmentTest {
    @Test
    void startsInProposed() {
        DeferralSegment item = DeferralSegments.newDeferralSegment("code-720", "name-624");
        assertEquals(DeferralSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DeferralSegment item = DeferralSegments.newDeferralSegment("code-720", "name-624");
        try {
            item.moveTo(DeferralSegmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralSegmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DeferralSegment item = DeferralSegments.newDeferralSegment("code-720", "name-624");
        item.setStatus(DeferralSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralSegmentStatus.PROPOSED), "move");
    }
}
