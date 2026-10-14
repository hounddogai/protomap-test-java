package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictTemplateScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictTemplateScoreStore store = StrictTemplateScoreStores.newMemoryStrictTemplateScoreStore();
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("code-62", "name-273");
        store.save(item);
        StrictTemplateScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
