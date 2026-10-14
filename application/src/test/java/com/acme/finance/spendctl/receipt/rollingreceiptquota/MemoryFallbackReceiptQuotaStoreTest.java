package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackReceiptQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackReceiptQuotaStore store = FallbackReceiptQuotaStores.newMemoryFallbackReceiptQuotaStore();
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("code-81", "name-19");
        store.save(item);
        FallbackReceiptQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
