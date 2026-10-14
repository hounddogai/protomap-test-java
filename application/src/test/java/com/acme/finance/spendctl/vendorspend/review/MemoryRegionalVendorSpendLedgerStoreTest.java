package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalVendorSpendLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalVendorSpendLedgerStore store = RegionalVendorSpendLedgerStores.newMemoryRegionalVendorSpendLedgerStore();
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("code-713", "name-423");
        store.save(item);
        RegionalVendorSpendLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
