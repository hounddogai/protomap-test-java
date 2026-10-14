package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseEstimateTest {
    @Test
    void startsInRequested() {
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("code-549", "title-804");
        assertEquals(RightOfUseEstimateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("code-549", "title-804");
        try {
            item.moveTo(RightOfUseEstimateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseEstimateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("code-549", "title-804");
        item.setStatus(RightOfUseEstimateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseEstimateStatus.REQUESTED), "move");
    }
}
