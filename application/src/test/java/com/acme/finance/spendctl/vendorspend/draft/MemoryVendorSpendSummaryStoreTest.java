package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendSummaryStore store = VendorSpendSummaryStores.newMemoryVendorSpendSummaryStore();
        VendorSpendSummary item = VendorSpendSummaries.newVendorSpendSummary("code-651", "name-571");
        store.save(item);
        VendorSpendSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
