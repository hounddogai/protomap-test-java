package com.acme.finance.revrec.contract.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractAssignmentStore store = ContractAssignmentStores.newMemoryContractAssignmentStore();
        ContractAssignment item = ContractAssignments.newContractAssignment("code-595", "label-683");
        store.save(item);
        ContractAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
