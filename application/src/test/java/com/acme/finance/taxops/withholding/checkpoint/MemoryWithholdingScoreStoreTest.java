package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingScoreStore store = WithholdingScoreStores.newMemoryWithholdingScoreStore();
        WithholdingScore item = WithholdingScores.newWithholdingScore("code-925", "label-14");
        store.save(item);
        WithholdingScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
