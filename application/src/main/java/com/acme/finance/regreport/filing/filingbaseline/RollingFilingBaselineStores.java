package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingFilingBaselineStores {
    private RollingFilingBaselineStores() {}

    public static RollingFilingBaselineStore newMemoryRollingFilingBaselineStore() {
        return new MemoryRollingFilingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingFilingBaselineStore newCachedRollingFilingBaselineStore(RollingFilingBaselineStore inner, int ttl, Clock clock) {
        return new CachedRollingFilingBaselineStore(
                inner,
                Caches.<RollingFilingBaseline>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingFilingBaseline> findRollingFilingBaselines(RollingFilingBaselineStore store, RollingFilingBaselineQuery query) {
        return query.apply(store.list());
    }
}
