package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseGroupStores {
    private PeriodCloseGroupStores() {}

    public static PeriodCloseGroupStore newMemoryPeriodCloseGroupStore() {
        return new MemoryPeriodCloseGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseGroupStore newCachedPeriodCloseGroupStore(PeriodCloseGroupStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseGroupStore(inner, Caches.<PeriodCloseGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseGroup> findPeriodCloseGroups(PeriodCloseGroupStore store, PeriodCloseGroupQuery query) {
        return query.apply(store.list());
    }
}
