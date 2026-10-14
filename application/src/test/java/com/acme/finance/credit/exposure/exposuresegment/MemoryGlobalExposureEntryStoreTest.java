package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalExposureEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalExposureEntryStore store = GlobalExposureEntryStores.newMemoryGlobalExposureEntryStore();
        GlobalExposureEntry item = GlobalExposureEntries.newGlobalExposureEntry("code-833", "name-310");
        store.save(item);
        GlobalExposureEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
