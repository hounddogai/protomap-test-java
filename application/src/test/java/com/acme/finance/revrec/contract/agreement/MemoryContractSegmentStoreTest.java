package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractSegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractSegmentStore store = ContractSegmentStores.newMemoryContractSegmentStore();
        ContractSegment item = ContractSegments.newContractSegment("code-805", "label-148");
        store.save(item);
        ContractSegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
