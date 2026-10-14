package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalNexusSlotStores {
    private SeasonalNexusSlotStores() {}

    public static SeasonalNexusSlotStore newMemorySeasonalNexusSlotStore() {
        return new MemorySeasonalNexusSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalNexusSlotStore newCachedSeasonalNexusSlotStore(SeasonalNexusSlotStore inner, int ttl, Clock clock) {
        return new CachedSeasonalNexusSlotStore(inner, Caches.<SeasonalNexusSlot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SeasonalNexusSlot> findSeasonalNexusSlots(SeasonalNexusSlotStore store, SeasonalNexusSlotQuery query) {
        return query.apply(store.list());
    }
}
