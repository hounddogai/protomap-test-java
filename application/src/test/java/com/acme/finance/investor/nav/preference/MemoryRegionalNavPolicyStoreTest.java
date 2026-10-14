package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalNavPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalNavPolicyStore store = RegionalNavPolicyStores.newMemoryRegionalNavPolicyStore();
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("code-123", "name-758");
        store.save(item);
        RegionalNavPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
