package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        FundLedgerStore store = FundLedgerStores.newMemoryFundLedgerStore();
        FundLedger item = FundLedgers.newFundLedger("code-185", "name-44");
        store.save(item);
        FundLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
