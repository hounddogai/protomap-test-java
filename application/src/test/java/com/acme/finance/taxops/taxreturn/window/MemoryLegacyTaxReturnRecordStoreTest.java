package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyTaxReturnRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyTaxReturnRecordStore store = LegacyTaxReturnRecordStores.newMemoryLegacyTaxReturnRecordStore();
        LegacyTaxReturnRecord item = LegacyTaxReturnRecords.newLegacyTaxReturnRecord("code-210", "title-776");
        store.save(item);
        LegacyTaxReturnRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
