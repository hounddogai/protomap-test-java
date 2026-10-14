package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryTemplateScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryTemplateScoreStore store = PrimaryTemplateScoreStores.newMemoryPrimaryTemplateScoreStore();
        PrimaryTemplateScore item = PrimaryTemplateScores.newPrimaryTemplateScore("code-112", "title-240");
        store.save(item);
        PrimaryTemplateScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
