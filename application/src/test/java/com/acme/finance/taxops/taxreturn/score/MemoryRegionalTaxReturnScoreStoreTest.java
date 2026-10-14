package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalTaxReturnScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalTaxReturnScoreStore store = RegionalTaxReturnScoreStores.newMemoryRegionalTaxReturnScoreStore();
        RegionalTaxReturnScore item = RegionalTaxReturnScores.newRegionalTaxReturnScore("code-834", "name-54");
        store.save(item);
        RegionalTaxReturnScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
