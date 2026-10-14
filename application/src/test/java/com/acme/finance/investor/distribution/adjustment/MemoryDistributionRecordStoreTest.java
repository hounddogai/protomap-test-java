package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionRecordStore store = DistributionRecordStores.newMemoryDistributionRecordStore();
        DistributionRecord item = DistributionRecords.newDistributionRecord("code-578", "name-395");
        store.save(item);
        DistributionRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
