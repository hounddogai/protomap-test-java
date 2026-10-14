package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryWithholdingMilestoneStores {
    private PrimaryWithholdingMilestoneStores() {}

    public static PrimaryWithholdingMilestoneStore newMemoryPrimaryWithholdingMilestoneStore() {
        return new MemoryPrimaryWithholdingMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryWithholdingMilestoneStore newCachedPrimaryWithholdingMilestoneStore(PrimaryWithholdingMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPrimaryWithholdingMilestoneStore(
                inner,
                Caches.<PrimaryWithholdingMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryWithholdingMilestone> findPrimaryWithholdingMilestones(PrimaryWithholdingMilestoneStore store, PrimaryWithholdingMilestoneQuery query) {
        return query.apply(store.list());
    }
}
