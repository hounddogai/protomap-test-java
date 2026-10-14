package com.acme.finance.spendctl.spendlimit.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalSpendLimitManifestTest {
    @Test
    void startsInCreated() {
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("code-357", "name-186");
        assertEquals(RegionalSpendLimitManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("code-357", "name-186");
        try {
            item.moveTo(RegionalSpendLimitManifestStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalSpendLimitManifestStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalSpendLimitManifest item = RegionalSpendLimitManifests.newRegionalSpendLimitManifest("code-357", "name-186");
        item.setStatus(RegionalSpendLimitManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalSpendLimitManifestStatus.CREATED), "move");
    }
}
