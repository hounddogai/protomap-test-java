package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingThresholdStore store = BillingThresholdStores.newMemoryBillingThresholdStore();
        BillingThreshold item = BillingThresholds.newBillingThreshold("code-899", "name-285");
        store.save(item);
        BillingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
