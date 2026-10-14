package com.acme.finance.closeops.accrual.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualClaimStore store = AccrualClaimStores.newMemoryAccrualClaimStore();
        AccrualClaim item = AccrualClaims.newAccrualClaim("code-151", "label-404");
        store.save(item);
        AccrualClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
