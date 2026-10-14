package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptPreferenceTest {
    @Test
    void startsInRequested() {
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("code-944", "title-39");
        assertEquals(ReceiptPreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("code-944", "title-39");
        try {
            item.moveTo(ReceiptPreferenceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReceiptPreferenceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("code-944", "title-39");
        item.setStatus(ReceiptPreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReceiptPreferenceStatus.REQUESTED), "move");
    }
}
