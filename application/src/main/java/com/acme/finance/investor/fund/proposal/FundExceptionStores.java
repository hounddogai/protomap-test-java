package com.acme.finance.investor.fund.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundExceptionStores {
    private FundExceptionStores() {}

    public static FundExceptionStore newMemoryFundExceptionStore() {
        return new MemoryFundExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundExceptionStore newCachedFundExceptionStore(FundExceptionStore inner, int ttl, Clock clock) {
        return new CachedFundExceptionStore(inner, Caches.<FundException>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundException> findFundExceptions(FundExceptionStore store, FundExceptionQuery query) {
        return query.apply(store.list());
    }
}
