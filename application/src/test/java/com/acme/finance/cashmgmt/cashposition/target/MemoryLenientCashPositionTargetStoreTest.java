package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCashPositionTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCashPositionTargetStore store = LenientCashPositionTargetStores.newMemoryLenientCashPositionTargetStore();
        LenientCashPositionTarget item = LenientCashPositionTargets.newLenientCashPositionTarget("code-780", "label-784");
        store.save(item);
        LenientCashPositionTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
