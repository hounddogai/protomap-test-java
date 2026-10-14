package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureProfileStore store = ExposureProfileStores.newMemoryExposureProfileStore();
        ExposureProfile item = ExposureProfiles.newExposureProfile("code-404", "name-328");
        store.save(item);
        ExposureProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
