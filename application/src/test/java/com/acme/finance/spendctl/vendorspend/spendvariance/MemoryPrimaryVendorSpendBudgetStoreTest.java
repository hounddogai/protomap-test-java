package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryVendorSpendBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryVendorSpendBudgetStore store = PrimaryVendorSpendBudgetStores.newMemoryPrimaryVendorSpendBudgetStore();
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("code-89", "name-881");
        store.save(item);
        PrimaryVendorSpendBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
