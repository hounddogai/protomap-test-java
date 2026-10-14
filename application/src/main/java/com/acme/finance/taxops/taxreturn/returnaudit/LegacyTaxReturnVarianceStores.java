package com.acme.finance.taxops.taxreturn.returnaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyTaxReturnVarianceStores {
    private LegacyTaxReturnVarianceStores() {}

    public static LegacyTaxReturnVarianceStore newMemoryLegacyTaxReturnVarianceStore() {
        return new MemoryLegacyTaxReturnVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyTaxReturnVarianceStore newCachedLegacyTaxReturnVarianceStore(LegacyTaxReturnVarianceStore inner, int ttl, Clock clock) {
        return new CachedLegacyTaxReturnVarianceStore(
                inner,
                Caches.<LegacyTaxReturnVariance>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyTaxReturnVariance> findLegacyTaxReturnVariances(LegacyTaxReturnVarianceStore store, LegacyTaxReturnVarianceQuery query) {
        return query.apply(store.list());
    }
}
