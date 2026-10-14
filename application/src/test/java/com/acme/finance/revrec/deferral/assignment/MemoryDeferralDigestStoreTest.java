package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralDigestStore store = DeferralDigestStores.newMemoryDeferralDigestStore();
        DeferralDigest item = DeferralDigests.newDeferralDigest("code-849", "name-987");
        store.save(item);
        DeferralDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
