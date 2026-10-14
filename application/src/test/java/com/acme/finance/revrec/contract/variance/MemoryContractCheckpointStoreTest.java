package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractCheckpointStore store = ContractCheckpointStores.newMemoryContractCheckpointStore();
        ContractCheckpoint item = ContractCheckpoints.newContractCheckpoint("code-964", "label-194");
        store.save(item);
        ContractCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
