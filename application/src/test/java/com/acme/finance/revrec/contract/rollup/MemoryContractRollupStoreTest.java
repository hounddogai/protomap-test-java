package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractRollupStore store = ContractRollupStores.newMemoryContractRollupStore();
        ContractRollup item = ContractRollups.newContractRollup("code-529", "title-148");
        store.save(item);
        ContractRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
