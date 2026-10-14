package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestTest {
    @Test
    void startsInOpen() {
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("code-624", "label-826");
        assertEquals(PrimaryReceiptManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("code-624", "label-826");
        try {
            item.moveTo(PrimaryReceiptManifestStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryReceiptManifestStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("code-624", "label-826");
        item.setStatus(PrimaryReceiptManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryReceiptManifestStatus.OPEN), "move");
    }
}
