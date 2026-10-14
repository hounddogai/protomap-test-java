package com.acme.finance.regreport.validation.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalValidationTargetStores {
    private RegionalValidationTargetStores() {}

    public static RegionalValidationTargetStore newMemoryRegionalValidationTargetStore() {
        return new MemoryRegionalValidationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalValidationTargetStore newCachedRegionalValidationTargetStore(RegionalValidationTargetStore inner, int ttl, Clock clock) {
        return new CachedRegionalValidationTargetStore(
                inner,
                Caches.<RegionalValidationTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalValidationTarget> findRegionalValidationTargets(RegionalValidationTargetStore store, RegionalValidationTargetQuery query) {
        return query.apply(store.list());
    }
}
