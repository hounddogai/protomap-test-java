package com.acme.finance.investor.fund.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyFundTargetStores {
    private LegacyFundTargetStores() {}

    public static LegacyFundTargetStore newMemoryLegacyFundTargetStore() {
        return new MemoryLegacyFundTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyFundTargetStore newCachedLegacyFundTargetStore(LegacyFundTargetStore inner, int ttl, Clock clock) {
        return new CachedLegacyFundTargetStore(inner, Caches.<LegacyFundTarget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LegacyFundTarget> findLegacyFundTargets(LegacyFundTargetStore store, LegacyFundTargetQuery query) {
        return query.apply(store.list());
    }
}
