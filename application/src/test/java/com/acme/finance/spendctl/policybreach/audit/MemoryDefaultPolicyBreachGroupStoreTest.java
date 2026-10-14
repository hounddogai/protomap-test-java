package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultPolicyBreachGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultPolicyBreachGroupStore store = DefaultPolicyBreachGroupStores.newMemoryDefaultPolicyBreachGroupStore();
        DefaultPolicyBreachGroup item = DefaultPolicyBreachGroups.newDefaultPolicyBreachGroup("code-15", "label-911");
        store.save(item);
        DefaultPolicyBreachGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
