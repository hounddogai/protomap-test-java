package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnRequestStore store = StatutoryReturnRequestStores.newMemoryStatutoryReturnRequestStore();
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("code-905", "label-635");
        store.save(item);
        StatutoryReturnRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
