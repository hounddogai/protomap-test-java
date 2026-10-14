package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTemplateDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTemplateDraftStore store = PendingTemplateDraftStores.newMemoryPendingTemplateDraftStore();
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("code-661", "title-999");
        store.save(item);
        PendingTemplateDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
