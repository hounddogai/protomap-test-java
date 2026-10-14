package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultTaxLotGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultTaxLotGroupStore store = DefaultTaxLotGroupStores.newMemoryDefaultTaxLotGroupStore();
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("code-581", "label-204");
        store.save(item);
        DefaultTaxLotGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
