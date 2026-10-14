package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementQuotaStore store = BankStatementQuotaStores.newMemoryBankStatementQuotaStore();
        BankStatementQuota item = BankStatementQuotas.newBankStatementQuota("code-444", "title-353");
        store.save(item);
        BankStatementQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
