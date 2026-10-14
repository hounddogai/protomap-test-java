package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralMilestoneStores {
    private DeferralMilestoneStores() {}

    public static DeferralMilestoneStore newMemoryDeferralMilestoneStore() {
        return new MemoryDeferralMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralMilestoneStore newCachedDeferralMilestoneStore(DeferralMilestoneStore inner, int ttl, Clock clock) {
        return new CachedDeferralMilestoneStore(inner, Caches.<DeferralMilestone>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<DeferralMilestone> findDeferralMilestones(DeferralMilestoneStore store, DeferralMilestoneQuery query) {
        return query.apply(store.list());
    }
}
