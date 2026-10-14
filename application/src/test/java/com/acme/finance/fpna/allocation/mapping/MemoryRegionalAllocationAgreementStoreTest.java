package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalAllocationAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalAllocationAgreementStore store = RegionalAllocationAgreementStores.newMemoryRegionalAllocationAgreementStore();
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("code-727", "label-207");
        store.save(item);
        RegionalAllocationAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
