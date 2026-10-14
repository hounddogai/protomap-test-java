package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionOverrideTest {
    @Test
    void startsInIdle() {
        StrictDistributionOverride item = StrictDistributionOverrides.newStrictDistributionOverride("code-37", "label-262");
        assertEquals(StrictDistributionOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        StrictDistributionOverride item = StrictDistributionOverrides.newStrictDistributionOverride("code-37", "label-262");
        try {
            item.moveTo(StrictDistributionOverrideStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictDistributionOverrideStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        StrictDistributionOverride item = StrictDistributionOverrides.newStrictDistributionOverride("code-37", "label-262");
        item.setStatus(StrictDistributionOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictDistributionOverrideStatus.IDLE), "move");
    }
}
