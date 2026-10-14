package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalAllocationItemStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalAllocationItemStore store = RegionalAllocationItemStores.newMemoryRegionalAllocationItemStore();
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("code-80", "name-537");
        store.save(item);
        RegionalAllocationItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
