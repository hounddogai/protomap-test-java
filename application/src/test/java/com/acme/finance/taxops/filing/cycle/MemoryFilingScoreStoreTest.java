package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingScoreStore store = FilingScoreStores.newMemoryFilingScoreStore();
        FilingScore item = FilingScores.newFilingScore("code-442", "label-410");
        store.save(item);
        FilingScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
