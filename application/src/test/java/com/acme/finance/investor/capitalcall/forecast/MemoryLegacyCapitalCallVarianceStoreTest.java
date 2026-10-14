package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCapitalCallVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCapitalCallVarianceStore store = LegacyCapitalCallVarianceStores.newMemoryLegacyCapitalCallVarianceStore();
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("code-734", "label-55");
        store.save(item);
        LegacyCapitalCallVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
