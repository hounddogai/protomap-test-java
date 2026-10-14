package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptPreferenceStore store = ReceiptPreferenceStores.newMemoryReceiptPreferenceStore();
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("code-944", "title-39");
        store.save(item);
        ReceiptPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
