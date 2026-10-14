package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimarySpendLimitTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimarySpendLimitTargetStore store = PrimarySpendLimitTargetStores.newMemoryPrimarySpendLimitTargetStore();
        PrimarySpendLimitTarget item = PrimarySpendLimitTargets.newPrimarySpendLimitTarget("code-375", "title-134");
        store.save(item);
        PrimarySpendLimitTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
