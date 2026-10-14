package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingClaimStore store = FilingClaimStores.newMemoryFilingClaimStore();
        FilingClaim item = FilingClaims.newFilingClaim("code-984", "title-922");
        store.save(item);
        FilingClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
