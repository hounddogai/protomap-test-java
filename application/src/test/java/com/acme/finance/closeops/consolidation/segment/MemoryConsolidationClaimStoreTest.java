package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationClaimStore store = ConsolidationClaimStores.newMemoryConsolidationClaimStore();
        ConsolidationClaim item = ConsolidationClaims.newConsolidationClaim("code-357", "title-684");
        store.save(item);
        ConsolidationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
