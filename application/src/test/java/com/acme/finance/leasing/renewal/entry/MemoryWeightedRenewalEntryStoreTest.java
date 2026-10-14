package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRenewalEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRenewalEntryStore store = WeightedRenewalEntryStores.newMemoryWeightedRenewalEntryStore();
        WeightedRenewalEntry item = WeightedRenewalEntries.newWeightedRenewalEntry("code-485", "title-23");
        store.save(item);
        WeightedRenewalEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
