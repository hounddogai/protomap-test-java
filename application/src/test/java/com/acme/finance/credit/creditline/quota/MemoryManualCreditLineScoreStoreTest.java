package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCreditLineScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCreditLineScoreStore store = ManualCreditLineScoreStores.newMemoryManualCreditLineScoreStore();
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("code-329", "label-500");
        store.save(item);
        ManualCreditLineScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
