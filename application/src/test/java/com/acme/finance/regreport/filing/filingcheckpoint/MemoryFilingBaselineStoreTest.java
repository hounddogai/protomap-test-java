package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingBaselineStore store = FilingBaselineStores.newMemoryFilingBaselineStore();
        FilingBaseline item = FilingBaselines.newFilingBaseline("code-665", "label-474");
        store.save(item);
        FilingBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
