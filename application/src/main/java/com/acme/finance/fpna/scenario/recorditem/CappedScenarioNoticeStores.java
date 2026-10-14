package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedScenarioNoticeStores {
    private CappedScenarioNoticeStores() {}

    public static CappedScenarioNoticeStore newMemoryCappedScenarioNoticeStore() {
        return new MemoryCappedScenarioNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedScenarioNoticeStore newCachedCappedScenarioNoticeStore(CappedScenarioNoticeStore inner, int ttl, Clock clock) {
        return new CachedCappedScenarioNoticeStore(
                inner,
                Caches.<CappedScenarioNotice>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CappedScenarioNotice> findCappedScenarioNotices(CappedScenarioNoticeStore store, CappedScenarioNoticeQuery query) {
        return query.apply(store.list());
    }
}
