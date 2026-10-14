package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralSlotStore store = CollateralSlotStores.newMemoryCollateralSlotStore();
        CollateralSlot item = CollateralSlots.newCollateralSlot("code-216", "label-333");
        store.save(item);
        CollateralSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
