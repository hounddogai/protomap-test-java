package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalThresholdStore store = RenewalThresholdStores.newMemoryRenewalThresholdStore();
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("code-840", "title-381");
        store.save(item);
        RenewalThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
