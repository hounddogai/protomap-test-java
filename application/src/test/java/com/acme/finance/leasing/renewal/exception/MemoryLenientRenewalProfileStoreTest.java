package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRenewalProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRenewalProfileStore store = LenientRenewalProfileStores.newMemoryLenientRenewalProfileStore();
        LenientRenewalProfile item = LenientRenewalProfiles.newLenientRenewalProfile("code-948", "label-41");
        store.save(item);
        LenientRenewalProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
