package com.acme.finance.fpna.headcountplan.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanManifestTest {
    @Test
    void startsInDraft() {
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("code-677", "title-743");
        assertEquals(RegionalHeadcountPlanManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("code-677", "title-743");
        try {
            item.moveTo(RegionalHeadcountPlanManifestStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalHeadcountPlanManifestStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalHeadcountPlanManifest item = RegionalHeadcountPlanManifests.newRegionalHeadcountPlanManifest("code-677", "title-743");
        item.setStatus(RegionalHeadcountPlanManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalHeadcountPlanManifestStatus.DRAFT), "move");
    }
}
