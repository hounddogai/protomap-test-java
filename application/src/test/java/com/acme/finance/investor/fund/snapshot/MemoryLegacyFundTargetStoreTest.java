package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyFundTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyFundTargetStore store = LegacyFundTargetStores.newMemoryLegacyFundTargetStore();
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("code-278", "label-208");
        store.save(item);
        LegacyFundTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
