package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionRollupStore store = CashPositionRollupStores.newMemoryCashPositionRollupStore();
        CashPositionRollup item = CashPositionRollups.newCashPositionRollup("code-283", "name-467");
        store.save(item);
        CashPositionRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
