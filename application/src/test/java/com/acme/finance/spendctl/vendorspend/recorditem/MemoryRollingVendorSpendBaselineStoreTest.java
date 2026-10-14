package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingVendorSpendBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingVendorSpendBaselineStore store = RollingVendorSpendBaselineStores.newMemoryRollingVendorSpendBaselineStore();
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("code-327", "title-80");
        store.save(item);
        RollingVendorSpendBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
