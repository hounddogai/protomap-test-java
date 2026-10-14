package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineTierStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineTierStore store = CreditLineTierStores.newMemoryCreditLineTierStore();
        CreditLineTier item = CreditLineTiers.newCreditLineTier("code-641", "label-738");
        store.save(item);
        CreditLineTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
