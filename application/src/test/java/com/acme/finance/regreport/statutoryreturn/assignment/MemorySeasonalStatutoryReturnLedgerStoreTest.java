package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalStatutoryReturnLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalStatutoryReturnLedgerStore store = SeasonalStatutoryReturnLedgerStores.newMemorySeasonalStatutoryReturnLedgerStore();
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("code-360", "label-34");
        store.save(item);
        SeasonalStatutoryReturnLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
