package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictNavPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictNavPolicyStore store = StrictNavPolicyStores.newMemoryStrictNavPolicyStore();
        StrictNavPolicy item = StrictNavPolicies.newStrictNavPolicy("code-9", "name-62");
        store.save(item);
        StrictNavPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
