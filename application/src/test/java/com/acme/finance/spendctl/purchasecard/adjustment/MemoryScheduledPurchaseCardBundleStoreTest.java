package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPurchaseCardBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPurchaseCardBundleStore store = ScheduledPurchaseCardBundleStores.newMemoryScheduledPurchaseCardBundleStore();
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("code-374", "name-9");
        store.save(item);
        ScheduledPurchaseCardBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
