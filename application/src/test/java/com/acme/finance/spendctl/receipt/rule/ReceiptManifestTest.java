package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptManifestTest {
    @Test
    void startsInCreated() {
        ReceiptManifest item = ReceiptManifests.newReceiptManifest("code-777", "name-788");
        assertEquals(ReceiptManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        ReceiptManifest item = ReceiptManifests.newReceiptManifest("code-777", "name-788");
        try {
            item.moveTo(ReceiptManifestStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptManifestStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ReceiptManifest item = ReceiptManifests.newReceiptManifest("code-777", "name-788");
        item.setStatus(ReceiptManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptManifestStatus.CREATED), "move");
    }
}
