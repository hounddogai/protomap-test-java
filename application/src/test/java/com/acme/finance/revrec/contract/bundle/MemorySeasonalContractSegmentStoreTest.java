package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalContractSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalContractSegmentStore store = SeasonalContractSegmentStores.newMemorySeasonalContractSegmentStore();
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("code-633", "label-596");
        store.save(item);
        SeasonalContractSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
