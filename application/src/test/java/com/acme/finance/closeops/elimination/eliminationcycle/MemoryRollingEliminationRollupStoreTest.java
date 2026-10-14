package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingEliminationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingEliminationRollupStore store = RollingEliminationRollupStores.newMemoryRollingEliminationRollupStore();
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("code-73", "name-885");
        store.save(item);
        RollingEliminationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
