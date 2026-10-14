package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalStatutoryReturnTargetStores {
    private RegionalStatutoryReturnTargetStores() {}

    public static RegionalStatutoryReturnTargetStore newMemoryRegionalStatutoryReturnTargetStore() {
        return new MemoryRegionalStatutoryReturnTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalStatutoryReturnTargetStore newCachedRegionalStatutoryReturnTargetStore(RegionalStatutoryReturnTargetStore inner, int ttl, Clock clock) {
        return new CachedRegionalStatutoryReturnTargetStore(
                inner,
                Caches.<RegionalStatutoryReturnTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RegionalStatutoryReturnTarget> findRegionalStatutoryReturnTargets(RegionalStatutoryReturnTargetStore store, RegionalStatutoryReturnTargetQuery query) {
        return query.apply(store.list());
    }
}
