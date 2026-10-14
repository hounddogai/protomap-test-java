package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalConsolidationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalConsolidationRollupStore store = SeasonalConsolidationRollupStores.newMemorySeasonalConsolidationRollupStore();
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("code-412", "title-672");
        store.save(item);
        SeasonalConsolidationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
