package com.acme.finance.investor.commitment.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCommitmentLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCommitmentLedgerStore store = AdaptiveCommitmentLedgerStores.newMemoryAdaptiveCommitmentLedgerStore();
        AdaptiveCommitmentLedger item = AdaptiveCommitmentLedgers.newAdaptiveCommitmentLedger("code-943", "label-434");
        store.save(item);
        AdaptiveCommitmentLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
