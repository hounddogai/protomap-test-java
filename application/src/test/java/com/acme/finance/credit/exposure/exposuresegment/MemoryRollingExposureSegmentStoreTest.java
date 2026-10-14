package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingExposureSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingExposureSegmentStore store = RollingExposureSegmentStores.newMemoryRollingExposureSegmentStore();
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("code-406", "label-307");
        store.save(item);
        RollingExposureSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
