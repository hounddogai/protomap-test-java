package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCashPositionQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCashPositionQuotaStore store = LegacyCashPositionQuotaStores.newMemoryLegacyCashPositionQuotaStore();
        LegacyCashPositionQuota item = LegacyCashPositionQuotas.newLegacyCashPositionQuota("code-600", "name-798");
        store.save(item);
        LegacyCashPositionQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
