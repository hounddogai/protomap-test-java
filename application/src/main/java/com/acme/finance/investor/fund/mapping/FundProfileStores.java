package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundProfileStores {
    private FundProfileStores() {}

    public static FundProfileStore newMemoryFundProfileStore() {
        return new MemoryFundProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundProfileStore newCachedFundProfileStore(FundProfileStore inner, int ttl, Clock clock) {
        return new CachedFundProfileStore(inner, Caches.<FundProfile>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FundProfile> findFundProfiles(FundProfileStore store, FundProfileQuery query) {
        return query.apply(store.list());
    }
}
