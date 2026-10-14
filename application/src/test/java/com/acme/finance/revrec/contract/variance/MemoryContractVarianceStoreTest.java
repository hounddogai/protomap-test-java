package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractVarianceStore store = ContractVarianceStores.newMemoryContractVarianceStore();
        ContractVariance item = ContractVariances.newContractVariance("code-229", "label-858");
        store.save(item);
        ContractVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
