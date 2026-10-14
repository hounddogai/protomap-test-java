package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredPolicyBreachScoreStores {
    private TieredPolicyBreachScoreStores() {}

    public static TieredPolicyBreachScoreStore newMemoryTieredPolicyBreachScoreStore() {
        return new MemoryTieredPolicyBreachScoreStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredPolicyBreachScoreStore newCachedTieredPolicyBreachScoreStore(TieredPolicyBreachScoreStore inner, int ttl, Clock clock) {
        return new CachedTieredPolicyBreachScoreStore(
                inner,
                Caches.<TieredPolicyBreachScore>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredPolicyBreachScore> findTieredPolicyBreachScores(TieredPolicyBreachScoreStore store, TieredPolicyBreachScoreQuery query) {
        return query.apply(store.list());
    }
}
