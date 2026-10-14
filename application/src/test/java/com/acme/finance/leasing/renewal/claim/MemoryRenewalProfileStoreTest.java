package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalProfileStore store = RenewalProfileStores.newMemoryRenewalProfileStore();
        RenewalProfile item = RenewalProfiles.newRenewalProfile("code-332", "title-299");
        store.save(item);
        RenewalProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
