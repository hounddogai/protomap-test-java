package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseTemplateStores {
    private PeriodCloseTemplateStores() {}

    public static PeriodCloseTemplateStore newMemoryPeriodCloseTemplateStore() {
        return new MemoryPeriodCloseTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseTemplateStore newCachedPeriodCloseTemplateStore(PeriodCloseTemplateStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseTemplateStore(inner, Caches.<PeriodCloseTemplate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseTemplate> findPeriodCloseTemplates(PeriodCloseTemplateStore store, PeriodCloseTemplateQuery query) {
        return query.apply(store.list());
    }
}
