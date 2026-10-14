package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPlanVersionLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPlanVersionLedgerStore store = StrictPlanVersionLedgerStores.newMemoryStrictPlanVersionLedgerStore();
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("code-939", "title-230");
        store.save(item);
        StrictPlanVersionLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
