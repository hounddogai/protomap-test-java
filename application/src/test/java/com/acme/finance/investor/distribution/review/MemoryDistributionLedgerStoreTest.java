package com.acme.finance.investor.distribution.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionLedgerStore store = DistributionLedgerStores.newMemoryDistributionLedgerStore();
        DistributionLedger item = DistributionLedgers.newDistributionLedger("code-434", "label-283");
        store.save(item);
        DistributionLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
