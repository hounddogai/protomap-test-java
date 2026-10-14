package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachItemStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachItemStore store = PolicyBreachItemStores.newMemoryPolicyBreachItemStore();
        PolicyBreachItem item = PolicyBreachItems.newPolicyBreachItem("code-57", "name-452");
        store.save(item);
        PolicyBreachItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
