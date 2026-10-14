package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryPolicyBreachOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryPolicyBreachOverrideStore store = PrimaryPolicyBreachOverrideStores.newMemoryPrimaryPolicyBreachOverrideStore();
        PrimaryPolicyBreachOverride item = PrimaryPolicyBreachOverrides.newPrimaryPolicyBreachOverride("code-716", "title-366");
        store.save(item);
        PrimaryPolicyBreachOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
