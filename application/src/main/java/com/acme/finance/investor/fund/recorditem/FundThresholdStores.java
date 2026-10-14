package com.acme.finance.investor.fund.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundThresholdStores {
    private FundThresholdStores() {}

    public static FundThresholdStore newMemoryFundThresholdStore() {
        return new MemoryFundThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundThresholdStore newCachedFundThresholdStore(FundThresholdStore inner, int ttl, Clock clock) {
        return new CachedFundThresholdStore(inner, Caches.<FundThreshold>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FundThreshold> findFundThresholds(FundThresholdStore store, FundThresholdQuery query) {
        return query.apply(store.list());
    }
}
