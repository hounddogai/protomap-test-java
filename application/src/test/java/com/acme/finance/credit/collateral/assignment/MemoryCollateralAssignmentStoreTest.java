package com.acme.finance.credit.collateral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralAssignmentStore store = CollateralAssignmentStores.newMemoryCollateralAssignmentStore();
        CollateralAssignment item = CollateralAssignments.newCollateralAssignment("code-736", "label-192");
        store.save(item);
        CollateralAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
