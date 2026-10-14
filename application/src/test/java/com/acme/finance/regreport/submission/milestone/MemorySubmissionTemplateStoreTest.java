package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionTemplateStore store = SubmissionTemplateStores.newMemorySubmissionTemplateStore();
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("code-236", "title-568");
        store.save(item);
        SubmissionTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
