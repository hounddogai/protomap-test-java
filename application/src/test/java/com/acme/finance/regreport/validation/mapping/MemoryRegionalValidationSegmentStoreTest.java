package com.acme.finance.regreport.validation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalValidationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalValidationSegmentStore store = RegionalValidationSegmentStores.newMemoryRegionalValidationSegmentStore();
        RegionalValidationSegment item = RegionalValidationSegments.newRegionalValidationSegment("code-114", "name-501");
        store.save(item);
        RegionalValidationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
