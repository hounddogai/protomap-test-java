package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantRollupStore store = CovenantRollupStores.newMemoryCovenantRollupStore();
        CovenantRollup item = CovenantRollups.newCovenantRollup("code-350", "name-658");
        store.save(item);
        CovenantRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
