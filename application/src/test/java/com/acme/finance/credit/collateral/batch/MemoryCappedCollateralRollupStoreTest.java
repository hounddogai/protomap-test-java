package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedCollateralRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedCollateralRollupStore store = CappedCollateralRollupStores.newMemoryCappedCollateralRollupStore();
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("code-119", "label-959");
        store.save(item);
        CappedCollateralRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
