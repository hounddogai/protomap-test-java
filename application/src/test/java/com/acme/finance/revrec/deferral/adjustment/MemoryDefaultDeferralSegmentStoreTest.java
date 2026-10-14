package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultDeferralSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultDeferralSegmentStore store = DefaultDeferralSegmentStores.newMemoryDefaultDeferralSegmentStore();
        DefaultDeferralSegment item = DefaultDeferralSegments.newDefaultDeferralSegment("code-915", "title-261");
        store.save(item);
        DefaultDeferralSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
