package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachTierStores {
    private LimitBreachTierStores() {}

    public static LimitBreachTierStore newMemoryLimitBreachTierStore() {
        return new MemoryLimitBreachTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachTierStore newCachedLimitBreachTierStore(LimitBreachTierStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachTierStore(inner, Caches.<LimitBreachTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LimitBreachTier> findLimitBreachTiers(LimitBreachTierStore store, LimitBreachTierQuery query) {
        return query.apply(store.list());
    }
}
