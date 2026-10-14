package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingEntryStore store = BillingEntryStores.newMemoryBillingEntryStore();
        BillingEntry item = BillingEntries.newBillingEntry("code-189", "label-690");
        store.save(item);
        BillingEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
