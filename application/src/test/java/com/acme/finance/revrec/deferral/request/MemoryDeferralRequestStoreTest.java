package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralRequestStore store = DeferralRequestStores.newMemoryDeferralRequestStore();
        DeferralRequest item = DeferralRequests.newDeferralRequest("code-555", "label-524");
        store.save(item);
        DeferralRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
