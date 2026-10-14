package com.acme.finance.revrec.billing.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingGroupStore store = BillingGroupStores.newMemoryBillingGroupStore();
        BillingGroup item = BillingGroups.newBillingGroup("code-357", "title-923");
        store.save(item);
        BillingGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
