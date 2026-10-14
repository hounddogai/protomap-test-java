package com.acme.finance.investor.distribution.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultDistributionOverrideTest {
    @Test
    void startsInNew() {
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("code-287", "label-363");
        assertEquals(DefaultDistributionOverrideStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("code-287", "label-363");
        try {
            item.moveTo(DefaultDistributionOverrideStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultDistributionOverrideStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultDistributionOverride item = DefaultDistributionOverrides.newDefaultDistributionOverride("code-287", "label-363");
        item.setStatus(DefaultDistributionOverrideStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultDistributionOverrideStatus.NEW), "move");
    }
}
