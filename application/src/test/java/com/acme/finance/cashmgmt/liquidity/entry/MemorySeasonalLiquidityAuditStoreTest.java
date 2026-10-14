package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalLiquidityAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalLiquidityAuditStore store = SeasonalLiquidityAuditStores.newMemorySeasonalLiquidityAuditStore();
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("code-788", "name-912");
        store.save(item);
        SeasonalLiquidityAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
