package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackCreditLineMilestoneStores {
    private FallbackCreditLineMilestoneStores() {}

    public static FallbackCreditLineMilestoneStore newMemoryFallbackCreditLineMilestoneStore() {
        return new MemoryFallbackCreditLineMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackCreditLineMilestoneStore newCachedFallbackCreditLineMilestoneStore(FallbackCreditLineMilestoneStore inner, int ttl, Clock clock) {
        return new CachedFallbackCreditLineMilestoneStore(
                inner,
                Caches.<FallbackCreditLineMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackCreditLineMilestone> findFallbackCreditLineMilestones(FallbackCreditLineMilestoneStore store, FallbackCreditLineMilestoneQuery query) {
        return query.apply(store.list());
    }
}
