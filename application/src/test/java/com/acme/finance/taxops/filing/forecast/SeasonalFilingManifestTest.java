package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingManifestTest {
    @Test
    void startsInProposed() {
        SeasonalFilingManifest item = SeasonalFilingManifests.newSeasonalFilingManifest("code-437", "title-697");
        assertEquals(SeasonalFilingManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        SeasonalFilingManifest item = SeasonalFilingManifests.newSeasonalFilingManifest("code-437", "title-697");
        try {
            item.moveTo(SeasonalFilingManifestStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFilingManifestStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        SeasonalFilingManifest item = SeasonalFilingManifests.newSeasonalFilingManifest("code-437", "title-697");
        item.setStatus(SeasonalFilingManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFilingManifestStatus.PROPOSED), "move");
    }
}
