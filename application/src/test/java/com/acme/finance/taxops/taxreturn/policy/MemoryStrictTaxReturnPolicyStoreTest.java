package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictTaxReturnPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictTaxReturnPolicyStore store = StrictTaxReturnPolicyStores.newMemoryStrictTaxReturnPolicyStore();
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("code-489", "title-587");
        store.save(item);
        StrictTaxReturnPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
