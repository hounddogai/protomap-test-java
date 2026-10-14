package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledRenewalRollupStores {
    private ScheduledRenewalRollupStores() {}

    public static ScheduledRenewalRollupStore newMemoryScheduledRenewalRollupStore() {
        return new MemoryScheduledRenewalRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledRenewalRollupStore newCachedScheduledRenewalRollupStore(ScheduledRenewalRollupStore inner, int ttl, Clock clock) {
        return new CachedScheduledRenewalRollupStore(
                inner,
                Caches.<ScheduledRenewalRollup>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledRenewalRollup> findScheduledRenewalRollups(ScheduledRenewalRollupStore store, ScheduledRenewalRollupQuery query) {
        return query.apply(store.list());
    }
}
