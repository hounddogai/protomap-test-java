package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalContractSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalContractSummaryStore store = GlobalContractSummaryStores.newMemoryGlobalContractSummaryStore();
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("code-748", "label-27");
        store.save(item);
        GlobalContractSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
