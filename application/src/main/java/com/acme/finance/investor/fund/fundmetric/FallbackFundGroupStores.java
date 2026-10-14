package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackFundGroupStores {
    private FallbackFundGroupStores() {}

    public static FallbackFundGroupStore newMemoryFallbackFundGroupStore() {
        return new MemoryFallbackFundGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackFundGroupStore newCachedFallbackFundGroupStore(FallbackFundGroupStore inner, int ttl, Clock clock) {
        return new CachedFallbackFundGroupStore(inner, Caches.<FallbackFundGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FallbackFundGroup> findFallbackFundGroups(FallbackFundGroupStore store, FallbackFundGroupQuery query) {
        return query.apply(store.list());
    }
}
