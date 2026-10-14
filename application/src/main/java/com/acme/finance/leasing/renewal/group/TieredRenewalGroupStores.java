package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredRenewalGroupStores {
    private TieredRenewalGroupStores() {}

    public static TieredRenewalGroupStore newMemoryTieredRenewalGroupStore() {
        return new MemoryTieredRenewalGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredRenewalGroupStore newCachedTieredRenewalGroupStore(TieredRenewalGroupStore inner, int ttl, Clock clock) {
        return new CachedTieredRenewalGroupStore(inner, Caches.<TieredRenewalGroup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TieredRenewalGroup> findTieredRenewalGroups(TieredRenewalGroupStore store, TieredRenewalGroupQuery query) {
        return query.apply(store.list());
    }
}
