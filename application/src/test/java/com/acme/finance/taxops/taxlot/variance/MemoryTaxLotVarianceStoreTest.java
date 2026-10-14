package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotVarianceStore store = TaxLotVarianceStores.newMemoryTaxLotVarianceStore();
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("code-816", "label-104");
        store.save(item);
        TaxLotVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
