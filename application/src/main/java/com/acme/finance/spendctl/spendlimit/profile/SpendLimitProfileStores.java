package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitProfileStores {
    private SpendLimitProfileStores() {}

    public static SpendLimitProfileStore newMemorySpendLimitProfileStore() {
        return new MemorySpendLimitProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitProfileStore newCachedSpendLimitProfileStore(SpendLimitProfileStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitProfileStore(inner, Caches.<SpendLimitProfile>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SpendLimitProfile> findSpendLimitProfiles(SpendLimitProfileStore store, SpendLimitProfileQuery query) {
        return query.apply(store.list());
    }
}
