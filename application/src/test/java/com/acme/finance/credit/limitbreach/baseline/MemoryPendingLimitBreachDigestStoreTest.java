package com.acme.finance.credit.limitbreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingLimitBreachDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingLimitBreachDigestStore store = PendingLimitBreachDigestStores.newMemoryPendingLimitBreachDigestStore();
        PendingLimitBreachDigest item = PendingLimitBreachDigests.newPendingLimitBreachDigest("code-617", "label-978");
        store.save(item);
        PendingLimitBreachDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
