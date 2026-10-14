package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyEliminationTierStores {
    private LegacyEliminationTierStores() {}

    public static LegacyEliminationTierStore newMemoryLegacyEliminationTierStore() {
        return new MemoryLegacyEliminationTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyEliminationTierStore newCachedLegacyEliminationTierStore(LegacyEliminationTierStore inner, int ttl, Clock clock) {
        return new CachedLegacyEliminationTierStore(
                inner,
                Caches.<LegacyEliminationTier>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyEliminationTier> findLegacyEliminationTiers(LegacyEliminationTierStore store, LegacyEliminationTierQuery query) {
        return query.apply(store.list());
    }
}
