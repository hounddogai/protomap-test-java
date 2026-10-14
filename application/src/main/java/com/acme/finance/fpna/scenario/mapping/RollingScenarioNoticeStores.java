package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingScenarioNoticeStores {
    private RollingScenarioNoticeStores() {}

    public static RollingScenarioNoticeStore newMemoryRollingScenarioNoticeStore() {
        return new MemoryRollingScenarioNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingScenarioNoticeStore newCachedRollingScenarioNoticeStore(RollingScenarioNoticeStore inner, int ttl, Clock clock) {
        return new CachedRollingScenarioNoticeStore(
                inner,
                Caches.<RollingScenarioNotice>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RollingScenarioNotice> findRollingScenarioNotices(RollingScenarioNoticeStore store, RollingScenarioNoticeQuery query) {
        return query.apply(store.list());
    }
}
