package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalTaxReturnLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalTaxReturnLedgerStore store = GlobalTaxReturnLedgerStores.newMemoryGlobalTaxReturnLedgerStore();
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("code-968", "label-547");
        store.save(item);
        GlobalTaxReturnLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
