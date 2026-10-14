package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictBillingSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictBillingSlotStore store = StrictBillingSlotStores.newMemoryStrictBillingSlotStore();
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("code-85", "title-103");
        store.save(item);
        StrictBillingSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
