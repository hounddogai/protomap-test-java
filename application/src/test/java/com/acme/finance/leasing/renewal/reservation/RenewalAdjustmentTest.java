package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalAdjustmentTest {
    @Test
    void startsInOpen() {
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("code-138", "title-299");
        assertEquals(RenewalAdjustmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("code-138", "title-299");
        try {
            item.moveTo(RenewalAdjustmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalAdjustmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RenewalAdjustment item = RenewalAdjustments.newRenewalAdjustment("code-138", "title-299");
        item.setStatus(RenewalAdjustmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalAdjustmentStatus.OPEN), "move");
    }
}
