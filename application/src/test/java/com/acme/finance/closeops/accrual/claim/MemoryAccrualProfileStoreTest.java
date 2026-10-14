package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualProfileStore store = AccrualProfileStores.newMemoryAccrualProfileStore();
        AccrualProfile item = AccrualProfiles.newAccrualProfile("code-333", "name-995");
        store.save(item);
        AccrualProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
