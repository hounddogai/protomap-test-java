package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotRecordStore store = TaxLotRecordStores.newMemoryTaxLotRecordStore();
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("code-247", "name-699");
        store.save(item);
        TaxLotRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
