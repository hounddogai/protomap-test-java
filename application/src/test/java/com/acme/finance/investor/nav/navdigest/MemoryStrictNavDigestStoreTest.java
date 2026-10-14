package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictNavDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictNavDigestStore store = StrictNavDigestStores.newMemoryStrictNavDigestStore();
        StrictNavDigest item = StrictNavDigests.newStrictNavDigest("code-739", "label-516");
        store.save(item);
        StrictNavDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
