package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalBankStatementEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalBankStatementEntryStore store = RegionalBankStatementEntryStores.newMemoryRegionalBankStatementEntryStore();
        RegionalBankStatementEntry item = RegionalBankStatementEntries.newRegionalBankStatementEntry("code-469", "name-787");
        store.save(item);
        RegionalBankStatementEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
