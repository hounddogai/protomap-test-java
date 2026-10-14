package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryContractCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryContractCycleStore store = PrimaryContractCycleStores.newMemoryPrimaryContractCycleStore();
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("code-213", "title-370");
        store.save(item);
        PrimaryContractCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
