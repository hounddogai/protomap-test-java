package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineQuotaStore store = CreditLineQuotaStores.newMemoryCreditLineQuotaStore();
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("code-297", "title-790");
        store.save(item);
        CreditLineQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
