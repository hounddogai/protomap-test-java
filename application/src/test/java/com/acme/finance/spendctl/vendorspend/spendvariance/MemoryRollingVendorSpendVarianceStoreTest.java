package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingVendorSpendVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingVendorSpendVarianceStore store = RollingVendorSpendVarianceStores.newMemoryRollingVendorSpendVarianceStore();
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("code-378", "title-545");
        store.save(item);
        RollingVendorSpendVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
