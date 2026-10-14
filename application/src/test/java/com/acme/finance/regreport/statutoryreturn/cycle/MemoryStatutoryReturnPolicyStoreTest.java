package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnPolicyStore store = StatutoryReturnPolicyStores.newMemoryStatutoryReturnPolicyStore();
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("code-292", "title-745");
        store.save(item);
        StatutoryReturnPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
