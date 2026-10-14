package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingProfileStore store = BillingProfileStores.newMemoryBillingProfileStore();
        BillingProfile item = BillingProfiles.newBillingProfile("code-838", "label-566");
        store.save(item);
        BillingProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
