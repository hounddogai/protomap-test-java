package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingExposureRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingExposureRollupStore store = PendingExposureRollupStores.newMemoryPendingExposureRollupStore();
        PendingExposureRollup item = PendingExposureRollups.newPendingExposureRollup("code-919", "label-219");
        store.save(item);
        PendingExposureRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
