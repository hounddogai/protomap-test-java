package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundTierStores {
    private FundTierStores() {}

    public static FundTierStore newMemoryFundTierStore() {
        return new MemoryFundTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundTierStore newCachedFundTierStore(FundTierStore inner, int ttl, Clock clock) {
        return new CachedFundTierStore(inner, Caches.<FundTier>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FundTier> findFundTiers(FundTierStore store, FundTierQuery query) {
        return query.apply(store.list());
    }
}
