package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseRuleStore store = LeaseRuleStores.newMemoryLeaseRuleStore();
        LeaseRule item = LeaseRules.newLeaseRule("code-88", "name-622");
        store.save(item);
        LeaseRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
