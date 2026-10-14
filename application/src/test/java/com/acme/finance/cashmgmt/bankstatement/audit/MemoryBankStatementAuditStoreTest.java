package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementAuditStore store = BankStatementAuditStores.newMemoryBankStatementAuditStore();
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("code-858", "title-456");
        store.save(item);
        BankStatementAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
