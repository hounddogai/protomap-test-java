package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnAdjustmentStore store = TaxReturnAdjustmentStores.newMemoryTaxReturnAdjustmentStore();
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("code-789", "name-617");
        store.save(item);
        TaxReturnAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
