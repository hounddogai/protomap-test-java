package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalFilingBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalFilingBaselineStore store = RegionalFilingBaselineStores.newMemoryRegionalFilingBaselineStore();
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("code-838", "name-910");
        store.save(item);
        RegionalFilingBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
