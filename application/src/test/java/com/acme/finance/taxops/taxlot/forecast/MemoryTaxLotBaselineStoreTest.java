package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotBaselineStore store = TaxLotBaselineStores.newMemoryTaxLotBaselineStore();
        TaxLotBaseline item = TaxLotBaselines.newTaxLotBaseline("code-556", "title-383");
        store.save(item);
        TaxLotBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
