package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepClaimTest {
    @Test
    void startsInOpen() {
        SweepClaim item = SweepClaims.newSweepClaim("code-754", "name-635");
        assertEquals(SweepClaimStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        SweepClaim item = SweepClaims.newSweepClaim("code-754", "name-635");
        try {
            item.moveTo(SweepClaimStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepClaimStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SweepClaim item = SweepClaims.newSweepClaim("code-754", "name-635");
        item.setStatus(SweepClaimStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepClaimStatus.OPEN), "move");
    }
}
