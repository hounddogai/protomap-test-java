package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualSubmissionRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualSubmissionRecordStore store = ManualSubmissionRecordStores.newMemoryManualSubmissionRecordStore();
        ManualSubmissionRecord item = ManualSubmissionRecords.newManualSubmissionRecord("code-370", "name-996");
        store.save(item);
        ManualSubmissionRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
