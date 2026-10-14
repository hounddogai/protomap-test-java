package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedTemplateSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedTemplateSegmentStore store = BatchedTemplateSegmentStores.newMemoryBatchedTemplateSegmentStore();
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("code-557", "name-512");
        store.save(item);
        BatchedTemplateSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
