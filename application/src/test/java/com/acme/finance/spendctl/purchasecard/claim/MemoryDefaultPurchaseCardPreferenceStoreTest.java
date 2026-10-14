package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultPurchaseCardPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultPurchaseCardPreferenceStore store = DefaultPurchaseCardPreferenceStores.newMemoryDefaultPurchaseCardPreferenceStore();
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("code-261", "label-974");
        store.save(item);
        DefaultPurchaseCardPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
