package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionDigestStore store = CashPositionDigestStores.newMemoryCashPositionDigestStore();
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("code-816", "title-841");
        store.save(item);
        CashPositionDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
