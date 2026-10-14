package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachLedgerStore store = PolicyBreachLedgerStores.newMemoryPolicyBreachLedgerStore();
        PolicyBreachLedger item = PolicyBreachLedgers.newPolicyBreachLedger("code-453", "name-830");
        store.save(item);
        PolicyBreachLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
