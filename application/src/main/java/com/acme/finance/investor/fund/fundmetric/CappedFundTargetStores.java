package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedFundTargetStores {
    private CappedFundTargetStores() {}

    public static CappedFundTargetStore newMemoryCappedFundTargetStore() {
        return new MemoryCappedFundTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedFundTargetStore newCachedCappedFundTargetStore(CappedFundTargetStore inner, int ttl, Clock clock) {
        return new CachedCappedFundTargetStore(inner, Caches.<CappedFundTarget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CappedFundTarget> findCappedFundTargets(CappedFundTargetStore store, CappedFundTargetQuery query) {
        return query.apply(store.list());
    }
}
