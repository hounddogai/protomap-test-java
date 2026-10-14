package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultSubmissionRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultSubmissionRollupStore store = DefaultSubmissionRollupStores.newMemoryDefaultSubmissionRollupStore();
        DefaultSubmissionRollup item = DefaultSubmissionRollups.newDefaultSubmissionRollup("code-508", "label-752");
        store.save(item);
        DefaultSubmissionRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
