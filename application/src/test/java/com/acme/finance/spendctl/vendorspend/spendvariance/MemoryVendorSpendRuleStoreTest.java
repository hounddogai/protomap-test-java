package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendRuleStore store = VendorSpendRuleStores.newMemoryVendorSpendRuleStore();
        VendorSpendRule item = VendorSpendRules.newVendorSpendRule("code-268", "name-50");
        store.save(item);
        VendorSpendRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
