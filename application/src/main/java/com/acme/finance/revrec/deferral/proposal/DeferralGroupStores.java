package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DeferralGroupStores {
    private DeferralGroupStores() {}

    public static DeferralGroupStore newMemoryDeferralGroupStore() {
        return new MemoryDeferralGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static DeferralGroupStore newCachedDeferralGroupStore(DeferralGroupStore inner, int ttl, Clock clock) {
        return new CachedDeferralGroupStore(inner, Caches.<DeferralGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<DeferralGroup> findDeferralGroups(DeferralGroupStore store, DeferralGroupQuery query) {
        return query.apply(store.list());
    }
}
