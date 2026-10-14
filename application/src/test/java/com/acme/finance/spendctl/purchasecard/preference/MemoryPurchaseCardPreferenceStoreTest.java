package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardPreferenceStore store = PurchaseCardPreferenceStores.newMemoryPurchaseCardPreferenceStore();
        PurchaseCardPreference item = PurchaseCardPreferences.newPurchaseCardPreference("code-603", "title-484");
        store.save(item);
        PurchaseCardPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
