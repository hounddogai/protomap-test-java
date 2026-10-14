package com.acme.finance.credit.collateral.collateralbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCollateralRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCollateralRequestStore store = LegacyCollateralRequestStores.newMemoryLegacyCollateralRequestStore();
        LegacyCollateralRequest item = LegacyCollateralRequests.newLegacyCollateralRequest("code-353", "name-271");
        store.save(item);
        LegacyCollateralRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
