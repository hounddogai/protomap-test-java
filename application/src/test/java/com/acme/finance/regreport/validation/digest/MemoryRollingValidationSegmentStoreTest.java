package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingValidationSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingValidationSegmentStore store = RollingValidationSegmentStores.newMemoryRollingValidationSegmentStore();
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("code-725", "label-144");
        store.save(item);
        RollingValidationSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
