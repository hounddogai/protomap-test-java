package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotAssignmentStore store = TaxLotAssignmentStores.newMemoryTaxLotAssignmentStore();
        TaxLotAssignment item = TaxLotAssignments.newTaxLotAssignment("code-150", "name-75");
        store.save(item);
        TaxLotAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
