package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureRollupStore store = ExposureRollupStores.newMemoryExposureRollupStore();
        ExposureRollup item = ExposureRollups.newExposureRollup("code-515", "label-41");
        store.save(item);
        ExposureRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
