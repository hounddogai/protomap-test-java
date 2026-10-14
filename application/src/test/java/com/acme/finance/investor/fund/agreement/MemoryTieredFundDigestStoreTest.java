package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredFundDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredFundDigestStore store = TieredFundDigestStores.newMemoryTieredFundDigestStore();
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("code-535", "name-610");
        store.save(item);
        TieredFundDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
