package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptBundleTest {
    @Test
    void startsInOpen() {
        ReceiptBundle item = ReceiptBundles.newReceiptBundle("code-486", "label-767");
        assertEquals(ReceiptBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        ReceiptBundle item = ReceiptBundles.newReceiptBundle("code-486", "label-767");
        try {
            item.moveTo(ReceiptBundleStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptBundleStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ReceiptBundle item = ReceiptBundles.newReceiptBundle("code-486", "label-767");
        item.setStatus(ReceiptBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptBundleStatus.OPEN), "move");
    }
}
