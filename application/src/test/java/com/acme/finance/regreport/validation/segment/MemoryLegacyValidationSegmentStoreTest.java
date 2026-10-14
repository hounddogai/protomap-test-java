package com.acme.finance.regreport.validation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyValidationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyValidationSegmentStore store = LegacyValidationSegmentStores.newMemoryLegacyValidationSegmentStore();
        LegacyValidationSegment item = LegacyValidationSegments.newLegacyValidationSegment("code-908", "name-91");
        store.save(item);
        LegacyValidationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
