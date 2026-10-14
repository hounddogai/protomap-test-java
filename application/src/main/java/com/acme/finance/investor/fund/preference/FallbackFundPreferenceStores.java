package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackFundPreferenceStores {
    private FallbackFundPreferenceStores() {}

    public static FallbackFundPreferenceStore newMemoryFallbackFundPreferenceStore() {
        return new MemoryFallbackFundPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackFundPreferenceStore newCachedFallbackFundPreferenceStore(FallbackFundPreferenceStore inner, int ttl, Clock clock) {
        return new CachedFallbackFundPreferenceStore(
                inner,
                Caches.<FallbackFundPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<FallbackFundPreference> findFallbackFundPreferences(FallbackFundPreferenceStore store, FallbackFundPreferenceQuery query) {
        return query.apply(store.list());
    }
}
