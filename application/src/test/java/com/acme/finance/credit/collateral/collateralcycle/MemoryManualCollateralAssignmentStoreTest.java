package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualCollateralAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualCollateralAssignmentStore store = ManualCollateralAssignmentStores.newMemoryManualCollateralAssignmentStore();
        ManualCollateralAssignment item = ManualCollateralAssignments.newManualCollateralAssignment("code-501", "title-1");
        store.save(item);
        ManualCollateralAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
