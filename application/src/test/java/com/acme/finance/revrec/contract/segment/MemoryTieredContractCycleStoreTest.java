package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredContractCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredContractCycleStore store = TieredContractCycleStores.newMemoryTieredContractCycleStore();
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("code-761", "label-883");
        store.save(item);
        TieredContractCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
