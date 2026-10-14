package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualStandalonePriceMilestoneStores {
    private ManualStandalonePriceMilestoneStores() {}

    public static ManualStandalonePriceMilestoneStore newMemoryManualStandalonePriceMilestoneStore() {
        return new MemoryManualStandalonePriceMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualStandalonePriceMilestoneStore newCachedManualStandalonePriceMilestoneStore(ManualStandalonePriceMilestoneStore inner, int ttl, Clock clock) {
        return new CachedManualStandalonePriceMilestoneStore(
                inner,
                Caches.<ManualStandalonePriceMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualStandalonePriceMilestone> findManualStandalonePriceMilestones(ManualStandalonePriceMilestoneStore store, ManualStandalonePriceMilestoneQuery query) {
        return query.apply(store.list());
    }
}
