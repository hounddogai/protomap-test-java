package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardManifestTest {
    @Test
    void startsInRequested() {
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("code-832", "label-486");
        assertEquals(PurchaseCardManifestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("code-832", "label-486");
        try {
            item.moveTo(PurchaseCardManifestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardManifestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("code-832", "label-486");
        item.setStatus(PurchaseCardManifestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardManifestStatus.REQUESTED), "move");
    }
}
