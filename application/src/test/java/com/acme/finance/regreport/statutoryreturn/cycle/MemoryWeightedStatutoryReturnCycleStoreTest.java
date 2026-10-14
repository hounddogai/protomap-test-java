package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedStatutoryReturnCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedStatutoryReturnCycleStore store = WeightedStatutoryReturnCycleStores.newMemoryWeightedStatutoryReturnCycleStore();
        WeightedStatutoryReturnCycle item = WeightedStatutoryReturnCycles.newWeightedStatutoryReturnCycle("code-975", "label-318");
        store.save(item);
        WeightedStatutoryReturnCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
