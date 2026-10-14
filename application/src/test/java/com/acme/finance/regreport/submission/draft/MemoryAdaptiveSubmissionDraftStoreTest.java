package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveSubmissionDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveSubmissionDraftStore store = AdaptiveSubmissionDraftStores.newMemoryAdaptiveSubmissionDraftStore();
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("code-480", "name-184");
        store.save(item);
        AdaptiveSubmissionDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
