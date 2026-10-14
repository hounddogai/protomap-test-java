package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalRequestStore store = RenewalRequestStores.newMemoryRenewalRequestStore();
        RenewalRequest item = RenewalRequests.newRenewalRequest("code-211", "name-153");
        store.save(item);
        RenewalRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
