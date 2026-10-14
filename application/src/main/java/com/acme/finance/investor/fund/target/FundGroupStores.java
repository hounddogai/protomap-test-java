package com.acme.finance.investor.fund.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundGroupStores {
    private FundGroupStores() {}

    public static FundGroupStore newMemoryFundGroupStore() {
        return new MemoryFundGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundGroupStore newCachedFundGroupStore(FundGroupStore inner, int ttl, Clock clock) {
        return new CachedFundGroupStore(inner, Caches.<FundGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<FundGroup> findFundGroups(FundGroupStore store, FundGroupQuery query) {
        return query.apply(store.list());
    }
}
