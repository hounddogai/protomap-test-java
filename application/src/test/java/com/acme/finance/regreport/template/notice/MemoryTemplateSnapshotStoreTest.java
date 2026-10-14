package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateSnapshotStore store = TemplateSnapshotStores.newMemoryTemplateSnapshotStore();
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("code-207", "title-932");
        store.save(item);
        TemplateSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
