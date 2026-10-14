package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedExposureRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedExposureRecordStore store = CappedExposureRecordStores.newMemoryCappedExposureRecordStore();
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("code-523", "name-500");
        store.save(item);
        CappedExposureRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
