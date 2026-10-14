package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalFilingClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalFilingClaimStore store = SeasonalFilingClaimStores.newMemorySeasonalFilingClaimStore();
        SeasonalFilingClaim item = SeasonalFilingClaims.newSeasonalFilingClaim("code-879", "name-707");
        store.save(item);
        SeasonalFilingClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
