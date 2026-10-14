package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCollateralLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCollateralLedgerStore store = GlobalCollateralLedgerStores.newMemoryGlobalCollateralLedgerStore();
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("code-694", "name-472");
        store.save(item);
        GlobalCollateralLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
