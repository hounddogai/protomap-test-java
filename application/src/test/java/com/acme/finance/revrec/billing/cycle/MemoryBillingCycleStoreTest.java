package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingCycleStore store = BillingCycleStores.newMemoryBillingCycleStore();
        BillingCycle item = BillingCycles.newBillingCycle("code-656", "name-727");
        store.save(item);
        BillingCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
