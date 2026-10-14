package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTaxLotCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTaxLotCycleStore store = PendingTaxLotCycleStores.newMemoryPendingTaxLotCycleStore();
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("code-573", "name-171");
        store.save(item);
        PendingTaxLotCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
