package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalTaxReturnAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalTaxReturnAdjustmentStore store = RegionalTaxReturnAdjustmentStores.newMemoryRegionalTaxReturnAdjustmentStore();
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("code-474", "title-764");
        store.save(item);
        RegionalTaxReturnAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
