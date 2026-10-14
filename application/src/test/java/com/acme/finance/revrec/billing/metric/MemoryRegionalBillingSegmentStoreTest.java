package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalBillingSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalBillingSegmentStore store = RegionalBillingSegmentStores.newMemoryRegionalBillingSegmentStore();
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("code-37", "title-924");
        store.save(item);
        RegionalBillingSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
