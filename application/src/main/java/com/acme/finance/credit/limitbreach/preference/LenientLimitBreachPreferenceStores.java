package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientLimitBreachPreferenceStores {
    private LenientLimitBreachPreferenceStores() {}

    public static LenientLimitBreachPreferenceStore newMemoryLenientLimitBreachPreferenceStore() {
        return new MemoryLenientLimitBreachPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientLimitBreachPreferenceStore newCachedLenientLimitBreachPreferenceStore(LenientLimitBreachPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLenientLimitBreachPreferenceStore(
                inner,
                Caches.<LenientLimitBreachPreference>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientLimitBreachPreference> findLenientLimitBreachPreferences(LenientLimitBreachPreferenceStore store, LenientLimitBreachPreferenceQuery query) {
        return query.apply(store.list());
    }
}
