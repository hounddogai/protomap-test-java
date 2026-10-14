package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingCovenantBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingCovenantBaselineStore store = RollingCovenantBaselineStores.newMemoryRollingCovenantBaselineStore();
        RollingCovenantBaseline item = RollingCovenantBaselines.newRollingCovenantBaseline("code-246", "title-49");
        store.save(item);
        RollingCovenantBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
