package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackSubmissionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackSubmissionOverrideStore store = FallbackSubmissionOverrideStores.newMemoryFallbackSubmissionOverrideStore();
        FallbackSubmissionOverride item = FallbackSubmissionOverrides.newFallbackSubmissionOverride("code-282", "name-731");
        store.save(item);
        FallbackSubmissionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
