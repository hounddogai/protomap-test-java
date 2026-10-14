package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractAdjustmentStore store = ContractAdjustmentStores.newMemoryContractAdjustmentStore();
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("code-808", "label-990");
        store.save(item);
        ContractAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
