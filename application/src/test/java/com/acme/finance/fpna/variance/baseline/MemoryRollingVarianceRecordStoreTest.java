package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingVarianceRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingVarianceRecordStore store = RollingVarianceRecordStores.newMemoryRollingVarianceRecordStore();
        RollingVarianceRecord item = RollingVarianceRecords.newRollingVarianceRecord("code-298", "name-377");
        store.save(item);
        RollingVarianceRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
