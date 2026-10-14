package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalFilingBaselineStores {
    private RegionalFilingBaselineStores() {}

    public static RegionalFilingBaselineStore newMemoryRegionalFilingBaselineStore() {
        return new MemoryRegionalFilingBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalFilingBaselineStore newCachedRegionalFilingBaselineStore(RegionalFilingBaselineStore inner, int ttl, Clock clock) {
        return new CachedRegionalFilingBaselineStore(
                inner,
                Caches.<RegionalFilingBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalFilingBaseline> findRegionalFilingBaselines(RegionalFilingBaselineStore store, RegionalFilingBaselineQuery query) {
        return query.apply(store.list());
    }
}
