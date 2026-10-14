package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveContractSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveContractSegmentStore store = AdaptiveContractSegmentStores.newMemoryAdaptiveContractSegmentStore();
        AdaptiveContractSegment item = AdaptiveContractSegments.newAdaptiveContractSegment("code-91", "label-628");
        store.save(item);
        AdaptiveContractSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
