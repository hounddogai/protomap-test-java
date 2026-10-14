package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallManifestTest {
    @Test
    void startsInOpen() {
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("code-248", "name-998");
        assertEquals(CapitalCallManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("code-248", "name-998");
        try {
            item.moveTo(CapitalCallManifestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallManifestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("code-248", "name-998");
        item.setStatus(CapitalCallManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallManifestStatus.OPEN), "move");
    }
}
