package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedContractAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedContractAssignmentStore store = WeightedContractAssignmentStores.newMemoryWeightedContractAssignmentStore();
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("code-773", "label-878");
        store.save(item);
        WeightedContractAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
