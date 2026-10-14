package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCommitmentWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCommitmentWindowStore store = GlobalCommitmentWindowStores.newMemoryGlobalCommitmentWindowStore();
        GlobalCommitmentWindow item = GlobalCommitmentWindows.newGlobalCommitmentWindow("code-726", "title-662");
        store.save(item);
        GlobalCommitmentWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
