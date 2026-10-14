package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractBundleStore store = ContractBundleStores.newMemoryContractBundleStore();
        ContractBundle item = ContractBundles.newContractBundle("code-470", "name-627");
        store.save(item);
        ContractBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
