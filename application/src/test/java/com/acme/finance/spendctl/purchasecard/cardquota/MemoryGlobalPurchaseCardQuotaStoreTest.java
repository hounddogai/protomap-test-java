package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPurchaseCardQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPurchaseCardQuotaStore store = GlobalPurchaseCardQuotaStores.newMemoryGlobalPurchaseCardQuotaStore();
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("code-717", "name-384");
        store.save(item);
        GlobalPurchaseCardQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
