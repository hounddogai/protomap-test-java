package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionMappingStore store = CashPositionMappingStores.newMemoryCashPositionMappingStore();
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("code-821", "title-486");
        store.save(item);
        CashPositionMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
