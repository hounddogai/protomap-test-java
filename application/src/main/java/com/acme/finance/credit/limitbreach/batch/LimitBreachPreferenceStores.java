package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachPreferenceStores {
    private LimitBreachPreferenceStores() {}

    public static LimitBreachPreferenceStore newMemoryLimitBreachPreferenceStore() {
        return new MemoryLimitBreachPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachPreferenceStore newCachedLimitBreachPreferenceStore(LimitBreachPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachPreferenceStore(
                inner,
                Caches.<LimitBreachPreference>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachPreference> findLimitBreachPreferences(LimitBreachPreferenceStore store, LimitBreachPreferenceQuery query) {
        return query.apply(store.list());
    }
}
