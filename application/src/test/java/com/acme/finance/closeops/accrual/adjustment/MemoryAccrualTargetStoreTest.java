package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualTargetStore store = AccrualTargetStores.newMemoryAccrualTargetStore();
        AccrualTarget item = AccrualTargets.newAccrualTarget("code-886", "title-300");
        store.save(item);
        AccrualTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
