package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotTargetStore store = TaxLotTargetStores.newMemoryTaxLotTargetStore();
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("code-330", "name-371");
        store.save(item);
        TaxLotTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
