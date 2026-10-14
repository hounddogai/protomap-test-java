package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitDigestStores {
    private SpendLimitDigestStores() {}

    public static SpendLimitDigestStore newMemorySpendLimitDigestStore() {
        return new MemorySpendLimitDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitDigestStore newCachedSpendLimitDigestStore(SpendLimitDigestStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitDigestStore(inner, Caches.<SpendLimitDigest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SpendLimitDigest> findSpendLimitDigests(SpendLimitDigestStore store, SpendLimitDigestQuery query) {
        return query.apply(store.list());
    }
}
