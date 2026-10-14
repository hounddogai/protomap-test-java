package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceDigestStore store = StandalonePriceDigestStores.newMemoryStandalonePriceDigestStore();
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("code-929", "name-276");
        store.save(item);
        StandalonePriceDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
