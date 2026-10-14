package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedCommitmentMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedCommitmentMappingStore store = CappedCommitmentMappingStores.newMemoryCappedCommitmentMappingStore();
        CappedCommitmentMapping item = CappedCommitmentMappings.newCappedCommitmentMapping("code-507", "name-100");
        store.save(item);
        CappedCommitmentMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
