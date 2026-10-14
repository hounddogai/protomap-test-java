package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundDigestStores {
    private FundDigestStores() {}

    public static FundDigestStore newMemoryFundDigestStore() {
        return new MemoryFundDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundDigestStore newCachedFundDigestStore(FundDigestStore inner, int ttl, Clock clock) {
        return new CachedFundDigestStore(inner, Caches.<FundDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FundDigest> findFundDigests(FundDigestStore store, FundDigestQuery query) {
        return query.apply(store.list());
    }
}
