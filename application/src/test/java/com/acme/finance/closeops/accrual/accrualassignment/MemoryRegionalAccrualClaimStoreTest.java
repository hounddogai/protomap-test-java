package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalAccrualClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalAccrualClaimStore store = RegionalAccrualClaimStores.newMemoryRegionalAccrualClaimStore();
        RegionalAccrualClaim item = RegionalAccrualClaims.newRegionalAccrualClaim("code-805", "name-12");
        store.save(item);
        RegionalAccrualClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
