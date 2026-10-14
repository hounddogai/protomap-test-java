package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachWindowStore store = PolicyBreachWindowStores.newMemoryPolicyBreachWindowStore();
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("code-862", "title-230");
        store.save(item);
        PolicyBreachWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
