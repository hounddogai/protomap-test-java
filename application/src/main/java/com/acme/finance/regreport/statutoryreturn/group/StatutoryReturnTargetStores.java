package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnTargetStores {
    private StatutoryReturnTargetStores() {}

    public static StatutoryReturnTargetStore newMemoryStatutoryReturnTargetStore() {
        return new MemoryStatutoryReturnTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnTargetStore newCachedStatutoryReturnTargetStore(StatutoryReturnTargetStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnTargetStore(
                inner,
                Caches.<StatutoryReturnTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnTarget> findStatutoryReturnTargets(StatutoryReturnTargetStore store, StatutoryReturnTargetQuery query) {
        return query.apply(store.list());
    }
}
