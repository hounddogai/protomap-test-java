package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralBaselineStore store = CollateralBaselineStores.newMemoryCollateralBaselineStore();
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("code-926", "label-633");
        store.save(item);
        CollateralBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
