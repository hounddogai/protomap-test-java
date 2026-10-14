package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractAllocationStore store = ContractAllocationStores.newMemoryContractAllocationStore();
        ContractAllocation item = ContractAllocations.newContractAllocation("code-749", "title-322");
        store.save(item);
        ContractAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
