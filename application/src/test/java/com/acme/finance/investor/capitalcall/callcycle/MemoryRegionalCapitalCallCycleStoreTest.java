package com.acme.finance.investor.capitalcall.callcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCapitalCallCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCapitalCallCycleStore store = RegionalCapitalCallCycleStores.newMemoryRegionalCapitalCallCycleStore();
        RegionalCapitalCallCycle item = RegionalCapitalCallCycles.newRegionalCapitalCallCycle("code-332", "name-87");
        store.save(item);
        RegionalCapitalCallCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
