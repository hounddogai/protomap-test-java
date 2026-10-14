package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalSegmentStore store = RenewalSegmentStores.newMemoryRenewalSegmentStore();
        RenewalSegment item = RenewalSegments.newRenewalSegment("code-381", "title-466");
        store.save(item);
        RenewalSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
