package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalValidationVarianceStores {
    private RegionalValidationVarianceStores() {}

    public static RegionalValidationVarianceStore newMemoryRegionalValidationVarianceStore() {
        return new MemoryRegionalValidationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalValidationVarianceStore newCachedRegionalValidationVarianceStore(RegionalValidationVarianceStore inner, int ttl, Clock clock) {
        return new CachedRegionalValidationVarianceStore(
                inner,
                Caches.<RegionalValidationVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalValidationVariance> findRegionalValidationVariances(RegionalValidationVarianceStore store, RegionalValidationVarianceQuery query) {
        return query.apply(store.list());
    }
}
