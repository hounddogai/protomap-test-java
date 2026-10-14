package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictCreditLineScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictCreditLineScoreStore store = StrictCreditLineScoreStores.newMemoryStrictCreditLineScoreStore();
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("code-131", "label-142");
        store.save(item);
        StrictCreditLineScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
