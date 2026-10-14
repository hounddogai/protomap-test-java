package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedLeaseRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedLeaseRuleStore store = WeightedLeaseRuleStores.newMemoryWeightedLeaseRuleStore();
        WeightedLeaseRule item = WeightedLeaseRules.newWeightedLeaseRule("code-291", "label-41");
        store.save(item);
        WeightedLeaseRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
