package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCommitmentCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCommitmentCycleStore store = SeasonalCommitmentCycleStores.newMemorySeasonalCommitmentCycleStore();
        SeasonalCommitmentCycle item = SeasonalCommitmentCycles.newSeasonalCommitmentCycle("code-392", "label-429");
        store.save(item);
        SeasonalCommitmentCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
