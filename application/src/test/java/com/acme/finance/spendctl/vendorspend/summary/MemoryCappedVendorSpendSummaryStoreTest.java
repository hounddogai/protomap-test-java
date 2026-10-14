package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedVendorSpendSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedVendorSpendSummaryStore store = CappedVendorSpendSummaryStores.newMemoryCappedVendorSpendSummaryStore();
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("code-711", "name-754");
        store.save(item);
        CappedVendorSpendSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
