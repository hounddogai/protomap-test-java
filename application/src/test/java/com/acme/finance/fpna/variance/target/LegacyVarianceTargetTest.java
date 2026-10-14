package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyVarianceTargetTest {
    @Test
    void startsInRequested() {
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("code-830", "name-956");
        assertEquals(LegacyVarianceTargetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("code-830", "name-956");
        try {
            item.moveTo(LegacyVarianceTargetStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyVarianceTargetStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("code-830", "name-956");
        item.setStatus(LegacyVarianceTargetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyVarianceTargetStatus.REQUESTED), "move");
    }
}
