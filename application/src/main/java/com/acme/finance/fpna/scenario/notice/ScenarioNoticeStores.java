package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioNoticeStores {
    private ScenarioNoticeStores() {}

    public static ScenarioNoticeStore newMemoryScenarioNoticeStore() {
        return new MemoryScenarioNoticeStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioNoticeStore newCachedScenarioNoticeStore(ScenarioNoticeStore inner, int ttl, Clock clock) {
        return new CachedScenarioNoticeStore(inner, Caches.<ScenarioNotice>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioNotice> findScenarioNotices(ScenarioNoticeStore store, ScenarioNoticeQuery query) {
        return query.apply(store.list());
    }
}
