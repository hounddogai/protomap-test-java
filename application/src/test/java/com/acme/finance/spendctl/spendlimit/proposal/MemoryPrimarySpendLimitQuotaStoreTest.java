package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimarySpendLimitQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimarySpendLimitQuotaStore store = PrimarySpendLimitQuotaStores.newMemoryPrimarySpendLimitQuotaStore();
        PrimarySpendLimitQuota item = PrimarySpendLimitQuotas.newPrimarySpendLimitQuota("code-437", "name-273");
        store.save(item);
        PrimarySpendLimitQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
