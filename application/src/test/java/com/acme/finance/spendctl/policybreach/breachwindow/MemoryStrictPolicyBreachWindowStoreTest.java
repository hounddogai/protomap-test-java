package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPolicyBreachWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPolicyBreachWindowStore store = StrictPolicyBreachWindowStores.newMemoryStrictPolicyBreachWindowStore();
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("code-377", "name-519");
        store.save(item);
        StrictPolicyBreachWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
