package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachExceptionStore store = PolicyBreachExceptionStores.newMemoryPolicyBreachExceptionStore();
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("code-370", "label-237");
        store.save(item);
        PolicyBreachException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
