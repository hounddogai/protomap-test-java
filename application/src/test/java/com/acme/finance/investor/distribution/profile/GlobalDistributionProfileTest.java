package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileTest {
    @Test
    void startsInCreated() {
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("code-168", "title-672");
        assertEquals(GlobalDistributionProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("code-168", "title-672");
        try {
            item.moveTo(GlobalDistributionProfileStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalDistributionProfileStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("code-168", "title-672");
        item.setStatus(GlobalDistributionProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalDistributionProfileStatus.CREATED), "move");
    }
}
