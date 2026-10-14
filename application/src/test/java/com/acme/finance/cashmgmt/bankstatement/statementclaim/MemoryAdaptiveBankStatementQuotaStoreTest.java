package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveBankStatementQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveBankStatementQuotaStore store = AdaptiveBankStatementQuotaStores.newMemoryAdaptiveBankStatementQuotaStore();
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("code-854", "name-878");
        store.save(item);
        AdaptiveBankStatementQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
