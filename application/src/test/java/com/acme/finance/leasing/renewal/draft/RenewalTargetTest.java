package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalTargetTest {
    @Test
    void startsInOpen() {
        RenewalTarget item = RenewalTargets.newRenewalTarget("code-446", "title-795");
        assertEquals(RenewalTargetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        RenewalTarget item = RenewalTargets.newRenewalTarget("code-446", "title-795");
        try {
            item.moveTo(RenewalTargetStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalTargetStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RenewalTarget item = RenewalTargets.newRenewalTarget("code-446", "title-795");
        item.setStatus(RenewalTargetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalTargetStatus.OPEN), "move");
    }
}
