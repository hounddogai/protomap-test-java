package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionQuotaStore store = CashPositionQuotaStores.newMemoryCashPositionQuotaStore();
        CashPositionQuota item = CashPositionQuotas.newCashPositionQuota("code-645", "title-557");
        store.save(item);
        CashPositionQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
