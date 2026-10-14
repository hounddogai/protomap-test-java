package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalTaxReturnPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalTaxReturnPolicyStore store = GlobalTaxReturnPolicyStores.newMemoryGlobalTaxReturnPolicyStore();
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("code-288", "name-391");
        store.save(item);
        GlobalTaxReturnPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
