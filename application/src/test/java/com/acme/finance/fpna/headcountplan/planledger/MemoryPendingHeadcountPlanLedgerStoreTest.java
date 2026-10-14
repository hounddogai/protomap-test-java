package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingHeadcountPlanLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingHeadcountPlanLedgerStore store = PendingHeadcountPlanLedgerStores.newMemoryPendingHeadcountPlanLedgerStore();
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("code-263", "title-858");
        store.save(item);
        PendingHeadcountPlanLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
