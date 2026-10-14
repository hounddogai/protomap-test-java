package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionClaimStore store = DistributionClaimStores.newMemoryDistributionClaimStore();
        DistributionClaim item = DistributionClaims.newDistributionClaim("code-323", "name-291");
        store.save(item);
        DistributionClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
