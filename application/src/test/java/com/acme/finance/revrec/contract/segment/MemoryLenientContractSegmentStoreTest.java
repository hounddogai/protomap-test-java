package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientContractSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientContractSegmentStore store = LenientContractSegmentStores.newMemoryLenientContractSegmentStore();
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("code-576", "title-653");
        store.save(item);
        LenientContractSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
