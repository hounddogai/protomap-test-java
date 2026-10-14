package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingCreditLineBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingCreditLineBundleStore store = RollingCreditLineBundleStores.newMemoryRollingCreditLineBundleStore();
        RollingCreditLineBundle item = RollingCreditLineBundles.newRollingCreditLineBundle("code-460", "label-120");
        store.save(item);
        RollingCreditLineBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
