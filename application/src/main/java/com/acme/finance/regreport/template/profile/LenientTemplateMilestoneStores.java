package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientTemplateMilestoneStores {
    private LenientTemplateMilestoneStores() {}

    public static LenientTemplateMilestoneStore newMemoryLenientTemplateMilestoneStore() {
        return new MemoryLenientTemplateMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientTemplateMilestoneStore newCachedLenientTemplateMilestoneStore(LenientTemplateMilestoneStore inner, int ttl, Clock clock) {
        return new CachedLenientTemplateMilestoneStore(
                inner,
                Caches.<LenientTemplateMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientTemplateMilestone> findLenientTemplateMilestones(LenientTemplateMilestoneStore store, LenientTemplateMilestoneQuery query) {
        return query.apply(store.list());
    }
}
