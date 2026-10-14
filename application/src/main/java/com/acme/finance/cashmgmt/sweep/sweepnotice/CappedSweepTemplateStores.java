package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedSweepTemplateStores {
    private CappedSweepTemplateStores() {}

    public static CappedSweepTemplateStore newMemoryCappedSweepTemplateStore() {
        return new MemoryCappedSweepTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedSweepTemplateStore newCachedCappedSweepTemplateStore(CappedSweepTemplateStore inner, int ttl, Clock clock) {
        return new CachedCappedSweepTemplateStore(inner, Caches.<CappedSweepTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CappedSweepTemplate> findCappedSweepTemplates(CappedSweepTemplateStore store, CappedSweepTemplateQuery query) {
        return query.apply(store.list());
    }
}
