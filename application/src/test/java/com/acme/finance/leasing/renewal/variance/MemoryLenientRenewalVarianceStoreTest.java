package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRenewalVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRenewalVarianceStore store = LenientRenewalVarianceStores.newMemoryLenientRenewalVarianceStore();
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("code-226", "title-594");
        store.save(item);
        LenientRenewalVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
