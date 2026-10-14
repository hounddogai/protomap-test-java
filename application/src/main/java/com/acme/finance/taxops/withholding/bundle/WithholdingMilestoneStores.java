package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingMilestoneStores {
    private WithholdingMilestoneStores() {}

    public static WithholdingMilestoneStore newMemoryWithholdingMilestoneStore() {
        return new MemoryWithholdingMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingMilestoneStore newCachedWithholdingMilestoneStore(WithholdingMilestoneStore inner, int ttl, Clock clock) {
        return new CachedWithholdingMilestoneStore(
                inner,
                Caches.<WithholdingMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WithholdingMilestone> findWithholdingMilestones(WithholdingMilestoneStore store, WithholdingMilestoneQuery query) {
        return query.apply(store.list());
    }
}
