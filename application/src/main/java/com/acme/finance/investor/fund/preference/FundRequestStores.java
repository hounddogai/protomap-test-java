package com.acme.finance.investor.fund.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundRequestStores {
    private FundRequestStores() {}

    public static FundRequestStore newMemoryFundRequestStore() {
        return new MemoryFundRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundRequestStore newCachedFundRequestStore(FundRequestStore inner, int ttl, Clock clock) {
        return new CachedFundRequestStore(inner, Caches.<FundRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FundRequest> findFundRequests(FundRequestStore store, FundRequestQuery query) {
        return query.apply(store.list());
    }
}
