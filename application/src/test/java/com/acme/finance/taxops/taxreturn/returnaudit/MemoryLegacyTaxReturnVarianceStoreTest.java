package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyTaxReturnVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyTaxReturnVarianceStore store = LegacyTaxReturnVarianceStores.newMemoryLegacyTaxReturnVarianceStore();
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("code-51", "name-259");
        store.save(item);
        LegacyTaxReturnVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
