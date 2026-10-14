package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultVendorSpendPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultVendorSpendPlanStore store = DefaultVendorSpendPlanStores.newMemoryDefaultVendorSpendPlanStore();
        DefaultVendorSpendPlan item = DefaultVendorSpendPlans.newDefaultVendorSpendPlan("code-906", "title-167");
        store.save(item);
        DefaultVendorSpendPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
