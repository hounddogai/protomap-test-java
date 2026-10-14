package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientVendorSpendBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientVendorSpendBaselineStore store = LenientVendorSpendBaselineStores.newMemoryLenientVendorSpendBaselineStore();
        LenientVendorSpendBaseline item = LenientVendorSpendBaselines.newLenientVendorSpendBaseline("code-666", "label-969");
        store.save(item);
        LenientVendorSpendBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
