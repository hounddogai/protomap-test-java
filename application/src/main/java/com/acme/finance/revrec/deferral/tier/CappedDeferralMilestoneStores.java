package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedDeferralMilestoneStores {
    private CappedDeferralMilestoneStores() {}

    public static CappedDeferralMilestoneStore newMemoryCappedDeferralMilestoneStore() {
        return new MemoryCappedDeferralMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedDeferralMilestoneStore newCachedCappedDeferralMilestoneStore(CappedDeferralMilestoneStore inner, int ttl, Clock clock) {
        return new CachedCappedDeferralMilestoneStore(
                inner,
                Caches.<CappedDeferralMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CappedDeferralMilestone> findCappedDeferralMilestones(CappedDeferralMilestoneStore store, CappedDeferralMilestoneQuery query) {
        return query.apply(store.list());
    }
}
