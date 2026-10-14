package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnGroupStore store = TaxReturnGroupStores.newMemoryTaxReturnGroupStore();
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("code-492", "label-823");
        store.save(item);
        TaxReturnGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
