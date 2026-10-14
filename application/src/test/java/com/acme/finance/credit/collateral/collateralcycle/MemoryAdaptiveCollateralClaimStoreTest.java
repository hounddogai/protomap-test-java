package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCollateralClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCollateralClaimStore store = AdaptiveCollateralClaimStores.newMemoryAdaptiveCollateralClaimStore();
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("code-299", "title-869");
        store.save(item);
        AdaptiveCollateralClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
