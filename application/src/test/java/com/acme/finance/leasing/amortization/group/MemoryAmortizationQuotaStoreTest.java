package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationQuotaStore store = AmortizationQuotaStores.newMemoryAmortizationQuotaStore();
        AmortizationQuota item = AmortizationQuotas.newAmortizationQuota("code-886", "label-963");
        store.save(item);
        AmortizationQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
