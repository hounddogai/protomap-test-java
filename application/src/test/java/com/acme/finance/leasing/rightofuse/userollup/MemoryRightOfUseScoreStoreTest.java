package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseScoreStore store = RightOfUseScoreStores.newMemoryRightOfUseScoreStore();
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("code-512", "name-72");
        store.save(item);
        RightOfUseScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
