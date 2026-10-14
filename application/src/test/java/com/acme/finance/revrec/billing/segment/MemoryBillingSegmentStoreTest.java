package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingSegmentStore store = BillingSegmentStores.newMemoryBillingSegmentStore();
        BillingSegment item = BillingSegments.newBillingSegment("code-195", "name-52");
        store.save(item);
        BillingSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
