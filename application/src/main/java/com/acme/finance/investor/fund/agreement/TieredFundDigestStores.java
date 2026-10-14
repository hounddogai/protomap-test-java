package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredFundDigestStores {
    private TieredFundDigestStores() {}

    public static TieredFundDigestStore newMemoryTieredFundDigestStore() {
        return new MemoryTieredFundDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredFundDigestStore newCachedTieredFundDigestStore(TieredFundDigestStore inner, int ttl, Clock clock) {
        return new CachedTieredFundDigestStore(inner, Caches.<TieredFundDigest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TieredFundDigest> findTieredFundDigests(TieredFundDigestStore store, TieredFundDigestQuery query) {
        return query.apply(store.list());
    }
}
