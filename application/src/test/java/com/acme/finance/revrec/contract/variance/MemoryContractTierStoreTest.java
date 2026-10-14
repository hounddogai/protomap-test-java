package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractTierStore store = ContractTierStores.newMemoryContractTierStore();
        ContractTier item = ContractTiers.newContractTier("code-165", "label-829");
        store.save(item);
        ContractTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
