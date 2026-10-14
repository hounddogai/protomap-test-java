package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachProfileStore store = PolicyBreachProfileStores.newMemoryPolicyBreachProfileStore();
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("code-156", "title-386");
        store.save(item);
        PolicyBreachProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
