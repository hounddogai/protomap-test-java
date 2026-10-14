package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotRequestStore store = TaxLotRequestStores.newMemoryTaxLotRequestStore();
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("code-666", "name-816");
        store.save(item);
        TaxLotRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
