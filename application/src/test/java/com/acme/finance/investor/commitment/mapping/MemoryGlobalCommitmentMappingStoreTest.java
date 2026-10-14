package com.acme.finance.investor.commitment.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCommitmentMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCommitmentMappingStore store = GlobalCommitmentMappingStores.newMemoryGlobalCommitmentMappingStore();
        GlobalCommitmentMapping item = GlobalCommitmentMappings.newGlobalCommitmentMapping("code-266", "title-580");
        store.save(item);
        GlobalCommitmentMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
