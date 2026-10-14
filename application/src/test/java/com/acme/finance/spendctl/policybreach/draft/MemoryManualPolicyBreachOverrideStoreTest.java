package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPolicyBreachOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPolicyBreachOverrideStore store = ManualPolicyBreachOverrideStores.newMemoryManualPolicyBreachOverrideStore();
        ManualPolicyBreachOverride item = ManualPolicyBreachOverrides.newManualPolicyBreachOverride("code-309", "label-123");
        store.save(item);
        ManualPolicyBreachOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
