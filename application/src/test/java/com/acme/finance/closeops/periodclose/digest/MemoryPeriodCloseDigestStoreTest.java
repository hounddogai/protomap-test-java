package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseDigestStore store = PeriodCloseDigestStores.newMemoryPeriodCloseDigestStore();
        PeriodCloseDigest item = PeriodCloseDigests.newPeriodCloseDigest("code-477", "label-91");
        store.save(item);
        PeriodCloseDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
