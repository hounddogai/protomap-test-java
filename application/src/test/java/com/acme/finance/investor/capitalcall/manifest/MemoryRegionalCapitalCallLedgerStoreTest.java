package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalCapitalCallLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalCapitalCallLedgerStore store = RegionalCapitalCallLedgerStores.newMemoryRegionalCapitalCallLedgerStore();
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("code-675", "title-582");
        store.save(item);
        RegionalCapitalCallLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
