package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedBillingQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedBillingQuotaStore store = WeightedBillingQuotaStores.newMemoryWeightedBillingQuotaStore();
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("code-152", "name-163");
        store.save(item);
        WeightedBillingQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
