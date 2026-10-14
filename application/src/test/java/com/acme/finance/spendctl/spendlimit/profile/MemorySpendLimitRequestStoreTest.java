package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitRequestStore store = SpendLimitRequestStores.newMemorySpendLimitRequestStore();
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("code-34", "title-548");
        store.save(item);
        SpendLimitRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
