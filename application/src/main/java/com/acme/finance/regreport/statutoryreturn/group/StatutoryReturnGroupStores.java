package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnGroupStores {
    private StatutoryReturnGroupStores() {}

    public static StatutoryReturnGroupStore newMemoryStatutoryReturnGroupStore() {
        return new MemoryStatutoryReturnGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnGroupStore newCachedStatutoryReturnGroupStore(StatutoryReturnGroupStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnGroupStore(
                inner,
                Caches.<StatutoryReturnGroup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnGroup> findStatutoryReturnGroups(StatutoryReturnGroupStore store, StatutoryReturnGroupQuery query) {
        return query.apply(store.list());
    }
}
