package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalEliminationQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalEliminationQuotaStore store = SeasonalEliminationQuotaStores.newMemorySeasonalEliminationQuotaStore();
        SeasonalEliminationQuota item = SeasonalEliminationQuotas.newSeasonalEliminationQuota("code-285", "name-513");
        store.save(item);
        SeasonalEliminationQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
