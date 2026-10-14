package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralLedgerStore store = DeferralLedgerStores.newMemoryDeferralLedgerStore();
        DeferralLedger item = DeferralLedgers.newDeferralLedger("code-503", "name-415");
        store.save(item);
        DeferralLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
