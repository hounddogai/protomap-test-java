package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalBankStatementProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalBankStatementProfileStore store = GlobalBankStatementProfileStores.newMemoryGlobalBankStatementProfileStore();
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("code-469", "title-25");
        store.save(item);
        GlobalBankStatementProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
