package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBankStatementTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        BankStatementTemplateStore store = BankStatementTemplateStores.newMemoryBankStatementTemplateStore();
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("code-776", "name-561");
        store.save(item);
        BankStatementTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
