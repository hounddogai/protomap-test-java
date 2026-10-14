package com.acme.finance.credit.collateral.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralRecordStore store = CollateralRecordStores.newMemoryCollateralRecordStore();
        CollateralRecord item = CollateralRecords.newCollateralRecord("code-770", "label-104");
        store.save(item);
        CollateralRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
