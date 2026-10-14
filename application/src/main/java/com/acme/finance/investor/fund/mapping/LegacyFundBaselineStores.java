package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyFundBaselineStores {
    private LegacyFundBaselineStores() {}

    public static LegacyFundBaselineStore newMemoryLegacyFundBaselineStore() {
        return new MemoryLegacyFundBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyFundBaselineStore newCachedLegacyFundBaselineStore(LegacyFundBaselineStore inner, int ttl, Clock clock) {
        return new CachedLegacyFundBaselineStore(inner, Caches.<LegacyFundBaseline>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LegacyFundBaseline> findLegacyFundBaselines(LegacyFundBaselineStore store, LegacyFundBaselineQuery query) {
        return query.apply(store.list());
    }
}
