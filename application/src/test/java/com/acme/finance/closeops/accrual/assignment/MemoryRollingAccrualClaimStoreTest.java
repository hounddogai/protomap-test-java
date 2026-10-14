package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingAccrualClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingAccrualClaimStore store = RollingAccrualClaimStores.newMemoryRollingAccrualClaimStore();
        RollingAccrualClaim item = RollingAccrualClaims.newRollingAccrualClaim("code-549", "name-184");
        store.save(item);
        RollingAccrualClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
