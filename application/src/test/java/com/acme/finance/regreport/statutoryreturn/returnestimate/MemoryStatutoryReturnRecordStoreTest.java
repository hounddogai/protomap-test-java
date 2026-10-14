package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnRecordStore store = StatutoryReturnRecordStores.newMemoryStatutoryReturnRecordStore();
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("code-175", "name-562");
        store.save(item);
        StatutoryReturnRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
