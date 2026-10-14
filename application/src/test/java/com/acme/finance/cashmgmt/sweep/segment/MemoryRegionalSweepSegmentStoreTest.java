package com.acme.finance.cashmgmt.sweep.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalSweepSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalSweepSegmentStore store = RegionalSweepSegmentStores.newMemoryRegionalSweepSegmentStore();
        RegionalSweepSegment item = RegionalSweepSegments.newRegionalSweepSegment("code-457", "name-398");
        store.save(item);
        RegionalSweepSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
