package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotTemplateStore store = TaxLotTemplateStores.newMemoryTaxLotTemplateStore();
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("code-927", "name-453");
        store.save(item);
        TaxLotTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
