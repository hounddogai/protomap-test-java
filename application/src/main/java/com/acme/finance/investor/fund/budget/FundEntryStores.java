package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundEntryStores {
    private FundEntryStores() {}

    public static FundEntryStore newMemoryFundEntryStore() {
        return new MemoryFundEntryStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundEntryStore newCachedFundEntryStore(FundEntryStore inner, int ttl, Clock clock) {
        return new CachedFundEntryStore(inner, Caches.<FundEntry>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FundEntry> findFundEntries(FundEntryStore store, FundEntryQuery query) {
        return query.apply(store.list());
    }
}
