package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualBaselineStore store = AccrualBaselineStores.newMemoryAccrualBaselineStore();
        AccrualBaseline item = AccrualBaselines.newAccrualBaseline("code-701", "name-992");
        store.save(item);
        AccrualBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
