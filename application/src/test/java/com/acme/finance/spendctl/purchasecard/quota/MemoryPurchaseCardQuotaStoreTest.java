package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardQuotaStore store = PurchaseCardQuotaStores.newMemoryPurchaseCardQuotaStore();
        PurchaseCardQuota item = PurchaseCardQuotas.newPurchaseCardQuota("code-780", "label-535");
        store.save(item);
        PurchaseCardQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
