package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCommitmentBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCommitmentBaselineStore store = LegacyCommitmentBaselineStores.newMemoryLegacyCommitmentBaselineStore();
        LegacyCommitmentBaseline item = LegacyCommitmentBaselines.newLegacyCommitmentBaseline("code-971", "name-969");
        store.save(item);
        LegacyCommitmentBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
