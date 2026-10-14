package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationTierStores {
    private EliminationTierStores() {}

    public static EliminationTierStore newMemoryEliminationTierStore() {
        return new MemoryEliminationTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationTierStore newCachedEliminationTierStore(EliminationTierStore inner, int ttl, Clock clock) {
        return new CachedEliminationTierStore(inner, Caches.<EliminationTier>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<EliminationTier> findEliminationTiers(EliminationTierStore store, EliminationTierQuery query) {
        return query.apply(store.list());
    }
}
