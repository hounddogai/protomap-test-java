package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSpendLimitDigestStores {
    private GlobalSpendLimitDigestStores() {}

    public static GlobalSpendLimitDigestStore newMemoryGlobalSpendLimitDigestStore() {
        return new MemoryGlobalSpendLimitDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSpendLimitDigestStore newCachedGlobalSpendLimitDigestStore(GlobalSpendLimitDigestStore inner, int ttl, Clock clock) {
        return new CachedGlobalSpendLimitDigestStore(
                inner,
                Caches.<GlobalSpendLimitDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalSpendLimitDigest> findGlobalSpendLimitDigests(GlobalSpendLimitDigestStore store, GlobalSpendLimitDigestQuery query) {
        return query.apply(store.list());
    }
}
