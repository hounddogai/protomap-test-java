package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FundPreferenceStores {
    private FundPreferenceStores() {}

    public static FundPreferenceStore newMemoryFundPreferenceStore() {
        return new MemoryFundPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static FundPreferenceStore newCachedFundPreferenceStore(FundPreferenceStore inner, int ttl, Clock clock) {
        return new CachedFundPreferenceStore(inner, Caches.<FundPreference>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<FundPreference> findFundPreferences(FundPreferenceStore store, FundPreferenceQuery query) {
        return query.apply(store.list());
    }
}
