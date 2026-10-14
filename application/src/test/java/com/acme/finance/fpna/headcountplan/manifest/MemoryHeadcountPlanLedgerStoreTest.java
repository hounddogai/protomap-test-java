package com.acme.finance.fpna.headcountplan.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanLedgerStore store = HeadcountPlanLedgerStores.newMemoryHeadcountPlanLedgerStore();
        HeadcountPlanLedger item = HeadcountPlanLedgers.newHeadcountPlanLedger("code-31", "label-287");
        store.save(item);
        HeadcountPlanLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
