package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingExposureTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingExposureTargetStore store = PendingExposureTargetStores.newMemoryPendingExposureTargetStore();
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("code-329", "title-643");
        store.save(item);
        PendingExposureTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
