package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReceiptBundleTest {
    @Test
    void startsInOpen() {
        DefaultReceiptBundle item = DefaultReceiptBundles.newDefaultReceiptBundle("code-258", "title-984");
        assertEquals(DefaultReceiptBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        DefaultReceiptBundle item = DefaultReceiptBundles.newDefaultReceiptBundle("code-258", "title-984");
        try {
            item.moveTo(DefaultReceiptBundleStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultReceiptBundleStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultReceiptBundle item = DefaultReceiptBundles.newDefaultReceiptBundle("code-258", "title-984");
        item.setStatus(DefaultReceiptBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultReceiptBundleStatus.OPEN), "move");
    }
}
