package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingMappingStore store = BillingMappingStores.newMemoryBillingMappingStore();
        BillingMapping item = BillingMappings.newBillingMapping("code-504", "name-541");
        store.save(item);
        BillingMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
