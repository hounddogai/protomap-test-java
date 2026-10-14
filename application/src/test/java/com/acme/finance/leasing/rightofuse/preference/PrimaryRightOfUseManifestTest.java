package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRightOfUseManifestTest {
    @Test
    void startsInCreated() {
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("code-617", "title-15");
        assertEquals(PrimaryRightOfUseManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("code-617", "title-15");
        try {
            item.moveTo(PrimaryRightOfUseManifestStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryRightOfUseManifestStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("code-617", "title-15");
        item.setStatus(PrimaryRightOfUseManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryRightOfUseManifestStatus.CREATED), "move");
    }
}
