package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryStandalonePriceRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryStandalonePriceRequestStore store = PrimaryStandalonePriceRequestStores.newMemoryPrimaryStandalonePriceRequestStore();
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("code-35", "title-928");
        store.save(item);
        PrimaryStandalonePriceRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
