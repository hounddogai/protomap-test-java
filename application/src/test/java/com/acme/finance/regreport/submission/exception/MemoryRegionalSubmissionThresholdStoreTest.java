package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalSubmissionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalSubmissionThresholdStore store = RegionalSubmissionThresholdStores.newMemoryRegionalSubmissionThresholdStore();
        RegionalSubmissionThreshold item = RegionalSubmissionThresholds.newRegionalSubmissionThreshold("code-585", "title-384");
        store.save(item);
        RegionalSubmissionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
