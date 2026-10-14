package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionBundleTest {
    @Test
    void startsInProposed() {
        DistributionBundle item = DistributionBundles.newDistributionBundle("code-881", "name-476");
        assertEquals(DistributionBundleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DistributionBundle item = DistributionBundles.newDistributionBundle("code-881", "name-476");
        try {
            item.moveTo(DistributionBundleStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionBundleStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DistributionBundle item = DistributionBundles.newDistributionBundle("code-881", "name-476");
        item.setStatus(DistributionBundleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionBundleStatus.PROPOSED), "move");
    }
}
