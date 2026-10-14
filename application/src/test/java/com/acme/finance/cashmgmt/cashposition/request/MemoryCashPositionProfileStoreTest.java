package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionProfileStore store = CashPositionProfileStores.newMemoryCashPositionProfileStore();
        CashPositionProfile item = CashPositionProfiles.newCashPositionProfile("code-578", "name-746");
        store.save(item);
        CashPositionProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
