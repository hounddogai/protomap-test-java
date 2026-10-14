package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPurchaseCardRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPurchaseCardRecordStore store = WeightedPurchaseCardRecordStores.newMemoryWeightedPurchaseCardRecordStore();
        WeightedPurchaseCardRecord item = WeightedPurchaseCardRecords.newWeightedPurchaseCardRecord("code-501", "name-286");
        store.save(item);
        WeightedPurchaseCardRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
