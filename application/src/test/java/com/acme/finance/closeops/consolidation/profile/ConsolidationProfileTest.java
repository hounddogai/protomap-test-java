package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationProfileTest {
    @Test
    void startsInOpen() {
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("code-84", "label-476");
        assertEquals(ConsolidationProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("code-84", "label-476");
        try {
            item.moveTo(ConsolidationProfileStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ConsolidationProfileStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ConsolidationProfile item = ConsolidationProfiles.newConsolidationProfile("code-84", "label-476");
        item.setStatus(ConsolidationProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ConsolidationProfileStatus.OPEN), "move");
    }
}
