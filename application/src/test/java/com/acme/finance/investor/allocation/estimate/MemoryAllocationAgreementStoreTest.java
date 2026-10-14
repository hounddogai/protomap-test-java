package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationAgreementStore store = AllocationAgreementStores.newMemoryAllocationAgreementStore();
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("code-466", "label-815");
        store.save(item);
        AllocationAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
