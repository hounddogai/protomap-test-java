package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TemplateMilestoneStores {
    private TemplateMilestoneStores() {}

    public static TemplateMilestoneStore newMemoryTemplateMilestoneStore() {
        return new MemoryTemplateMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static TemplateMilestoneStore newCachedTemplateMilestoneStore(TemplateMilestoneStore inner, int ttl, Clock clock) {
        return new CachedTemplateMilestoneStore(inner, Caches.<TemplateMilestone>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<TemplateMilestone> findTemplateMilestones(TemplateMilestoneStore store, TemplateMilestoneQuery query) {
        return query.apply(store.list());
    }
}
