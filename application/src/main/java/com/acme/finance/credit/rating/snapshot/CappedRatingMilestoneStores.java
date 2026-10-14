package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedRatingMilestoneStores {
    private CappedRatingMilestoneStores() {}

    public static CappedRatingMilestoneStore newMemoryCappedRatingMilestoneStore() {
        return new MemoryCappedRatingMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedRatingMilestoneStore newCachedCappedRatingMilestoneStore(CappedRatingMilestoneStore inner, int ttl, Clock clock) {
        return new CachedCappedRatingMilestoneStore(
                inner,
                Caches.<CappedRatingMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<CappedRatingMilestone> findCappedRatingMilestones(CappedRatingMilestoneStore store, CappedRatingMilestoneQuery query) {
        return query.apply(store.list());
    }
}
