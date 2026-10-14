package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachEntryStore store = PolicyBreachEntryStores.newMemoryPolicyBreachEntryStore();
        PolicyBreachEntry item = PolicyBreachEntries.newPolicyBreachEntry("code-417", "title-543");
        store.save(item);
        PolicyBreachEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
