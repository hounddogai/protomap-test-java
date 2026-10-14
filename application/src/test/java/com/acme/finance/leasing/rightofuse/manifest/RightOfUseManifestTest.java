package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseManifestTest {
    @Test
    void startsInOpen() {
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("code-361", "title-510");
        assertEquals(RightOfUseManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("code-361", "title-510");
        try {
            item.moveTo(RightOfUseManifestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseManifestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("code-361", "title-510");
        item.setStatus(RightOfUseManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseManifestStatus.OPEN), "move");
    }
}
