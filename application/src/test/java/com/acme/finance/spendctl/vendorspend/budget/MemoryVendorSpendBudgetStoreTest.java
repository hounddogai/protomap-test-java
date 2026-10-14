package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendBudgetStore store = VendorSpendBudgetStores.newMemoryVendorSpendBudgetStore();
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("code-311", "label-957");
        store.save(item);
        VendorSpendBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
