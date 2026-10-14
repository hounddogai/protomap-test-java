package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingRemeasurementProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingRemeasurementProposalStore store = PendingRemeasurementProposalStores.newMemoryPendingRemeasurementProposalStore();
        PendingRemeasurementProposal item = PendingRemeasurementProposals.newPendingRemeasurementProposal("code-119", "title-244");
        store.save(item);
        PendingRemeasurementProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
