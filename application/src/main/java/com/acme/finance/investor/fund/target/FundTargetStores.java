package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundTargetStores {
    private FundTargetStores() {}

    public static FundTargetStore newMemoryFundTargetStore() {
        return new MemoryFundTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundTargetStore newCachedFundTargetStore(FundTargetStore inner, int ttl, Clock clock) {
        return new CachedFundTargetStore(inner, Caches.<FundTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FundTarget> findFundTargets(FundTargetStore store, FundTargetQuery query) {
        return query.apply(store.list());
    }
}
