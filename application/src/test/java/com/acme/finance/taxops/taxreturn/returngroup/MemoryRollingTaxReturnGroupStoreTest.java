package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingTaxReturnGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingTaxReturnGroupStore store = RollingTaxReturnGroupStores.newMemoryRollingTaxReturnGroupStore();
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("code-986", "label-453");
        store.save(item);
        RollingTaxReturnGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
