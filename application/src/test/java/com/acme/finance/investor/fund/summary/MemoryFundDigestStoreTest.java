package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        FundDigestStore store = FundDigestStores.newMemoryFundDigestStore();
        FundDigest item = FundDigests.newFundDigest("code-800", "title-793");
        store.save(item);
        FundDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
