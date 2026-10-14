package com.acme.finance.taxops.taxlot.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotRollupStore store = TaxLotRollupStores.newMemoryTaxLotRollupStore();
        TaxLotRollup item = TaxLotRollups.newTaxLotRollup("code-708", "label-238");
        store.save(item);
        TaxLotRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
