package com.acme.finance.revrec.standaloneprice.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StandalonePriceMilestoneStores {
    private StandalonePriceMilestoneStores() {}

    public static StandalonePriceMilestoneStore newMemoryStandalonePriceMilestoneStore() {
        return new MemoryStandalonePriceMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static StandalonePriceMilestoneStore newCachedStandalonePriceMilestoneStore(StandalonePriceMilestoneStore inner, int ttl, Clock clock) {
        return new CachedStandalonePriceMilestoneStore(
                inner,
                Caches.<StandalonePriceMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<StandalonePriceMilestone> findStandalonePriceMilestones(StandalonePriceMilestoneStore store, StandalonePriceMilestoneQuery query) {
        return query.apply(store.list());
    }
}
