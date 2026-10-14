package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceBundleTest {
    @Test
    void startsInRequested() {
        VarianceBundle item = VarianceBundles.newVarianceBundle("code-192", "name-23");
        assertEquals(VarianceBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        VarianceBundle item = VarianceBundles.newVarianceBundle("code-192", "name-23");
        try {
            item.moveTo(VarianceBundleStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceBundleStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        VarianceBundle item = VarianceBundles.newVarianceBundle("code-192", "name-23");
        item.setStatus(VarianceBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceBundleStatus.REQUESTED), "move");
    }
}
