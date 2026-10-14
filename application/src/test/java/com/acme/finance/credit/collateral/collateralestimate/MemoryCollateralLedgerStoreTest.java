package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralLedgerStore store = CollateralLedgerStores.newMemoryCollateralLedgerStore();
        CollateralLedger item = CollateralLedgers.newCollateralLedger("code-747", "name-8");
        store.save(item);
        CollateralLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
