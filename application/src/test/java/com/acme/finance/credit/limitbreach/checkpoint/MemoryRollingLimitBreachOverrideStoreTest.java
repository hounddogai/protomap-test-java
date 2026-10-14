package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingLimitBreachOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingLimitBreachOverrideStore store = RollingLimitBreachOverrideStores.newMemoryRollingLimitBreachOverrideStore();
        RollingLimitBreachOverride item = RollingLimitBreachOverrides.newRollingLimitBreachOverride("code-348", "name-631");
        store.save(item);
        RollingLimitBreachOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
