package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredAccrualClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredAccrualClaimStore store = TieredAccrualClaimStores.newMemoryTieredAccrualClaimStore();
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("code-31", "name-310");
        store.save(item);
        TieredAccrualClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
