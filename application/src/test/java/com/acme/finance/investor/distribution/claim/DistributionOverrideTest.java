package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionOverrideTest {
    @Test
    void startsInOpen() {
        DistributionOverride item = DistributionOverrides.newDistributionOverride("code-981", "name-817");
        assertEquals(DistributionOverrideStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        DistributionOverride item = DistributionOverrides.newDistributionOverride("code-981", "name-817");
        try {
            item.moveTo(DistributionOverrideStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionOverrideStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DistributionOverride item = DistributionOverrides.newDistributionOverride("code-981", "name-817");
        item.setStatus(DistributionOverrideStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionOverrideStatus.OPEN), "move");
    }
}
