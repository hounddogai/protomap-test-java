package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedContractBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedContractBundleStore store = BatchedContractBundleStores.newMemoryBatchedContractBundleStore();
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("code-770", "name-738");
        store.save(item);
        BatchedContractBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
