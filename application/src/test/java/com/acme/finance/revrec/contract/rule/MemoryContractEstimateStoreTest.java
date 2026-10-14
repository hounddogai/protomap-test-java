package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractEstimateStore store = ContractEstimateStores.newMemoryContractEstimateStore();
        ContractEstimate item = ContractEstimates.newContractEstimate("code-785", "name-392");
        store.save(item);
        ContractEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
